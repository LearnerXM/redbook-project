package com.judecodes.redbook.controller;

import com.judecodes.redbook.common.BaseResponse;
import com.judecodes.redbook.common.ResultUtils;
import com.judecodes.redbook.model.dto.file.ChangeAvatarRequest;
import com.judecodes.redbook.model.dto.file.UploadAvatarRequest;
import com.judecodes.redbook.model.vo.user.UserLoginVo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/file")
public class FileController {
    //TODO
    //上传头像
    @PostMapping("/uploadAvatar")
    public BaseResponse<UserLoginVo> uploadAvatar(@RequestBody UploadAvatarRequest request) {

        UserLoginVo userLoginVo = new UserLoginVo();
        return ResultUtils.success(userLoginVo);
    }
//TODO
    //修改头像
    @PostMapping("/modifyAvatar")
    public BaseResponse<UserLoginVo> modifyAvatar(@RequestBody ChangeAvatarRequest request) {

        UserLoginVo userLoginVo = new UserLoginVo();
        return ResultUtils.success(userLoginVo);
    }
}
