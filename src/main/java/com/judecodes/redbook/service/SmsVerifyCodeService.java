package com.judecodes.redbook.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.judecodes.redbook.model.dto.sms.SendCodeRequest;
import com.judecodes.redbook.model.dto.sms.ValidCodeRequest;
import com.judecodes.redbook.model.dto.user.SMSLoginRequest;
import com.judecodes.redbook.model.entity.SmsVerifyCode;

/**
* @author Lip
* @description 针对表【sms_verify_code(短信验证码存储表)】的数据库操作Service
* @createDate 2025-11-03 13:30:08
*/
public interface SmsVerifyCodeService extends IService<SmsVerifyCode> {
    public Boolean sendCode(SendCodeRequest request);
    public void verifyCode(ValidCodeRequest request);

}
