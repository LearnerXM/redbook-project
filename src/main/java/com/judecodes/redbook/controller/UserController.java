package com.judecodes.redbook.controller;


import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import com.judecodes.redbook.common.BaseResponse;
import com.judecodes.redbook.common.ResultUtils;
import com.judecodes.redbook.exception.BizErrorCode;
import com.judecodes.redbook.exception.ThrowUtils;
import com.judecodes.redbook.model.dto.user.*;
import com.judecodes.redbook.model.vo.user.UserLoginVo;
import com.judecodes.redbook.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    //获取信息
    @PostMapping("/getInfo")
    public BaseResponse<UserLoginVo> getInfo() {

        UserLoginVo userLoginVo = userService.getUserInfo(StpUtil.getLoginIdAsLong());
        return ResultUtils.success(userLoginVo);
    }


    //修改昵称
    @PostMapping("/modifyNickname")
    public BaseResponse<UserLoginVo> modifyNickname(@Valid @RequestBody ChangeNicknameRequest request) {

        UserLoginVo userLoginVo = userService.modifyNickname(request);
        return ResultUtils.success(userLoginVo);
    }

    //修改简介
    @PostMapping("/modifyBio")
    public BaseResponse<UserLoginVo> modifyBio(@Valid @RequestBody ChangeBioRequest request) {

        UserLoginVo userLoginVo = userService.modifyBio(request);
        return ResultUtils.success(userLoginVo);
    }

    //修改手机号
    @PostMapping("/modifyPhone")
    public BaseResponse<UserLoginVo> modifyPhone(@Valid @RequestBody ChangePhoneRequest request) {

        UserLoginVo userLoginVo = userService.modifyPhone(request);
        return ResultUtils.success(userLoginVo);
    }

    //修改密码
    @PostMapping("/modifyPassword")
    public BaseResponse<String> modifyPassword(@Valid  @RequestBody ChangePasswordRequest request) {
        userService.modifyPassword(request);
        return ResultUtils.success("修改成功");
    }






}
