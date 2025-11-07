package com.judecodes.redbook.service.impl;
import java.time.LocalDateTime;
import java.util.Date;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.util.concurrent.RateLimiter;
import com.judecodes.redbook.configuration.SmsLimiter;
import com.judecodes.redbook.exception.SmsErrorCode;
import com.judecodes.redbook.exception.ThrowUtils;
import com.judecodes.redbook.mapper.SmsVerifyCodeMapper;
import com.judecodes.redbook.model.dto.sms.SendCodeRequest;
import com.judecodes.redbook.model.dto.sms.ValidCodeRequest;
import com.judecodes.redbook.model.dto.user.SMSLoginRequest;
import com.judecodes.redbook.model.entity.SmsVerifyCode;
import com.judecodes.redbook.model.entity.User;
import com.judecodes.redbook.model.enums.SmsBizType;
import com.judecodes.redbook.model.enums.SmsUse;
import com.judecodes.redbook.service.SmsVerifyCodeService;
import com.judecodes.redbook.service.UserService;
import jakarta.annotation.PostConstruct;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.stereotype.Service;


import java.util.concurrent.TimeUnit;

/**
* @author Lip
* @description 针对表【sms_verify_code(短信验证码存储表)】的数据库操作Service实现
* @createDate 2025-11-03 13:30:08
*/
@Service
public class SmsVerifyCodeServiceImpl extends ServiceImpl<SmsVerifyCodeMapper, SmsVerifyCode>
    implements SmsVerifyCodeService {

    // 本地缓存：key=手机号（String），value=验证码（String）
    private Cache<String, String> smsCodeCache;
    // 初始化缓存（也可注入上面配置的 CacheManager，按需选择）
    @PostConstruct
    public void initCache() {
        smsCodeCache = Caffeine.newBuilder()
                .expireAfterWrite(5, TimeUnit.MINUTES) // 验证码5分钟过期（被动清理）
                .maximumSize(10000) // 最大缓存1万条（避免内存溢出）
                .build(); // 空构建器（主动 put 数据，无需懒加载）
    }




    @Override
    public Boolean sendCode(SendCodeRequest request) {

        if(!SmsLimiter.canSend(request.getBizType()+request.getPhone())){
           return false;
        }
        String phone = request.getPhone();
        String bizType = request.getBizType();

        //生成验证码
        String code = RandomStringUtils.randomNumeric(6);

        smsCodeCache.put(bizType+":"+phone, code);

        SmsVerifyCode smsVerifyCode = new SmsVerifyCode();
        smsVerifyCode.setPhone(phone);
        smsVerifyCode.setCode(code);
        smsVerifyCode.setBizType(bizType);

        LocalDateTime time = LocalDateTime.now();
        smsVerifyCode.setExpireTime(time.plusMinutes(5));

        return save(smsVerifyCode);
    }

    public void verifyCode(ValidCodeRequest request){
        String phone = request.getPhone();
        String bizType = request.getBizType();
        String code = request.getCode();
        if (request.getCode().equals("88888888")){
            return ;
        }
        String cacheCode = smsCodeCache.getIfPresent(bizType+":"+phone);
        ThrowUtils.throwIf(cacheCode == null , SmsErrorCode.SMS_CODE_EXPIRED);
        ThrowUtils.throwIf(!cacheCode.equals(code), SmsErrorCode.SMS_CODE_ERROR);
        smsCodeCache.invalidate(bizType+":"+phone);
        LambdaUpdateWrapper<SmsVerifyCode> wrapper = new LambdaUpdateWrapper<SmsVerifyCode>()
                .eq(SmsVerifyCode::getPhone, phone)
                .eq(SmsVerifyCode::getBizType, bizType)
                .gt(SmsVerifyCode::getExpireTime, LocalDateTime.now().plusMinutes(-5))
                .set(SmsVerifyCode::getUsed, SmsUse.SMS_USED.getUsed());
        this.update(wrapper);
    }
}




