package com.judecodes.redbook.controller;


import com.judecodes.redbook.common.BaseResponse;

import com.judecodes.redbook.common.ResultUtils;
import com.judecodes.redbook.exception.*;
import com.judecodes.redbook.model.dto.user.LoginRequest;
import com.judecodes.redbook.model.dto.user.SMSLoginRequest;

import com.judecodes.redbook.model.dto.sms.SendCodeRequest;
import com.judecodes.redbook.model.vo.user.UserLoginVo;
import com.judecodes.redbook.service.SmsVerifyCodeService;
import com.judecodes.redbook.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;
    @Autowired
    private SmsVerifyCodeService smsVerifyCodeService;

    @PostMapping("/sms/send")
    public BaseResponse<Boolean> send(@Valid @RequestBody SendCodeRequest request){
        Boolean result = smsVerifyCodeService.sendCode(request);

        ThrowUtils.throwIf(!result,SmsErrorCode.SMS_SEND_LIMIT_ERROR);
        return ResultUtils.success();

    }

    @PostMapping("/login")
    public BaseResponse<UserLoginVo> login(@Valid @RequestBody LoginRequest request){

        UserLoginVo loginVo=userService.login(request);

        return ResultUtils.success(loginVo);
    }

    @PostMapping("/login/sms")
    public BaseResponse<UserLoginVo> loginSms(@Valid @RequestBody SMSLoginRequest request){
        UserLoginVo loginVo=userService.loginSms(request);
        return ResultUtils.success(loginVo) ;

    }

}
