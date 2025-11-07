package com.judecodes.redbook.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.judecodes.redbook.model.dto.file.ChangeAvatarRequest;
import com.judecodes.redbook.model.dto.user.*;
import com.judecodes.redbook.model.entity.User;
import com.judecodes.redbook.model.vo.user.UserLoginVo;

/**
* @author Lip
* @description 针对表【user(用户基础信息表)】的数据库操作Service
* @createDate 2025-11-02 15:31:06
*/
public interface UserService extends IService<User> {



    public UserLoginVo login(LoginRequest request);

    public UserLoginVo loginSms(SMSLoginRequest request);

    public void register(SMSLoginRequest request);

    public UserLoginVo getUserInfo(Long id);

    public UserLoginVo modifyNickname(ChangeNicknameRequest request);

    public UserLoginVo modifyBio(ChangeBioRequest request);

    public UserLoginVo modifyPhone(ChangePhoneRequest request);

    public void modifyPassword(ChangePasswordRequest request);

    public UserLoginVo modifyAvatar(ChangeAvatarRequest request);


}
