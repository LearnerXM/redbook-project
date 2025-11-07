package com.judecodes.redbook.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.judecodes.redbook.model.entity.SmsVerifyCode;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Lip
* @description 针对表【sms_verify_code(短信验证码存储表)】的数据库操作Mapper
* @createDate 2025-11-03 13:30:08
* @Entity generator.domain.SmsVerifyCode
*/
@Mapper
public interface SmsVerifyCodeMapper extends BaseMapper<SmsVerifyCode> {

}




