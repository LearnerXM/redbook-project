package com.judecodes.redbook.service.impl;



import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.judecodes.redbook.exception.AuthErrorCode;
import com.judecodes.redbook.exception.ThrowUtils;
import com.judecodes.redbook.exception.UserErrorCode;
import com.judecodes.redbook.mapper.UserMapper;
import com.judecodes.redbook.model.dto.file.ChangeAvatarRequest;
import com.judecodes.redbook.model.dto.sms.ValidCodeRequest;
import com.judecodes.redbook.model.dto.user.*;
import com.judecodes.redbook.model.entity.User;
import com.judecodes.redbook.model.enums.SmsBizType;
import com.judecodes.redbook.model.vo.user.UserLoginVo;
import com.judecodes.redbook.service.SmsVerifyCodeService;
import com.judecodes.redbook.service.UserService;
import com.judecodes.redbook.utils.PasswordEncoderUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Lip
 * @description 针对表【user(用户基础信息表)】的数据库操作Service实现
 * @createDate 2025-11-02 15:31:06
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
        implements UserService {

    @Autowired
    private SmsVerifyCodeService smsVerifyCodeService;

    @Override
    public UserLoginVo login(LoginRequest request) {
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("username", request.getUsername());
        User user = this.getOne(userQueryWrapper);
        ThrowUtils.throwIf(user == null, AuthErrorCode.USERNAME_ERROR);
        user = this.getOne(userQueryWrapper);
        String password = user.getPassword();
        ThrowUtils.throwIf(!PasswordEncoderUtil.verifyPassword(request.getPassword(), password), AuthErrorCode.PASSWORD_ERROR);

        Long id = user.getId();
        StpUtil.login(id);
        UserLoginVo loginVo = new UserLoginVo();
        BeanUtil.copyProperties(user, loginVo);
        return loginVo;
    }

    @Override
    public UserLoginVo loginSms(SMSLoginRequest request) {

        String phone = request.getPhone();
        LambdaQueryWrapper<User> userQueryWrapper = new LambdaQueryWrapper<User>();
        userQueryWrapper.eq(User::getPhone, phone);
        User user = this.getOne(userQueryWrapper);
        if (user == null) {
            register(request);
            user = this.getOne(userQueryWrapper);
            ThrowUtils.throwIf(user==null,AuthErrorCode.USERNAME_ERROR);
        }else {
            ValidCodeRequest validCodeRequest = new ValidCodeRequest();
            BeanUtil.copyProperties(request, validCodeRequest);
            validCodeRequest.setBizType(SmsBizType.LOGIN_OR_REGISTRATION.getType());
            smsVerifyCodeService.verifyCode(validCodeRequest);
        }
        Long id = user.getId();
        StpUtil.login(id);
        UserLoginVo loginVo = new UserLoginVo();
        BeanUtil.copyProperties(user, loginVo);
        return loginVo;
    }

    @Override
    public void register(SMSLoginRequest request) {
        ValidCodeRequest validCodeRequest = new ValidCodeRequest();
        BeanUtil.copyProperties(request, validCodeRequest);
        validCodeRequest.setBizType(SmsBizType.LOGIN_OR_REGISTRATION.getType());
        smsVerifyCodeService.verifyCode(validCodeRequest);
        LambdaQueryWrapper<User> userQueryWrapper = new LambdaQueryWrapper<User>();
        userQueryWrapper.eq(User::getPhone, request.getPhone());

        User relterUser = this.getOne(userQueryWrapper);
        ThrowUtils.throwIf(relterUser != null, UserErrorCode.USER_ALREADY_EXISTS);
        String phone = request.getPhone();
        User user = new User();
        user.setUsername(phone);
        String rowPassword = PasswordEncoderUtil.generateRandomDefaultPwd();
        String encryptPassword = PasswordEncoderUtil.encryptPassword(rowPassword);
        user.setPassword(encryptPassword);
        user.setPhone(phone);
        user.setNickname("用户"+ RandomUtil.randomString(10));
        boolean result = this.save(user);
        ThrowUtils.throwIf(!result, UserErrorCode.USER_NOT_REGISTER_ERROR);
    }

    @Override
    public UserLoginVo getUserInfo(Long id) {
        User user = this.getById(id);
        ThrowUtils.throwIf(user == null, UserErrorCode.USER_NOT_FOUND_ERROR);
        UserLoginVo userLoginVo = new UserLoginVo();
        BeanUtil.copyProperties(user, userLoginVo);
        return userLoginVo;

    }

    @Override
    public UserLoginVo modifyNickname(ChangeNicknameRequest request) {
        long id = StpUtil.getLoginIdAsLong();
        User user = this.getById(id);
        user.setNickname(request.getNickname());
        boolean result = this.updateById(user);
        ThrowUtils.throwIf(!result, UserErrorCode.USER_NICKNAME_ERROR);
        UserLoginVo loginVo = new UserLoginVo();
        BeanUtil.copyProperties(user, loginVo);
        return loginVo;
    }

    @Override
    public UserLoginVo modifyBio(ChangeBioRequest request) {
        long id = StpUtil.getLoginIdAsLong();
        User user = this.getById(id);
        user.setBio(request.getBio());
        boolean result = this.updateById(user);
        ThrowUtils.throwIf(!result, UserErrorCode.USER_BIO_ERROR);
        UserLoginVo loginVo = new UserLoginVo();
        BeanUtil.copyProperties(user, loginVo);
        return loginVo;

    }

    @Override
    public UserLoginVo modifyPhone(ChangePhoneRequest request) {
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("phone", request.getPhone());
        boolean exists = this.exists(userQueryWrapper);
        ThrowUtils.throwIf(exists, UserErrorCode.USER_PHONE_ALREADY_EXISTS);
        ValidCodeRequest validCodeRequest = new ValidCodeRequest();
        BeanUtil.copyProperties(request, validCodeRequest);
        validCodeRequest.setBizType(SmsBizType.MODIFY_PHONE.getType());
        smsVerifyCodeService.verifyCode(validCodeRequest);
        long id = StpUtil.getLoginIdAsLong();
        User user = this.getById(id);
        user.setPhone(request.getPhone());
        user.setUsername(request.getPhone());
        boolean result = this.updateById(user);
        ThrowUtils.throwIf(!result, UserErrorCode.USER_PHONE_ERROR);
        UserLoginVo loginVo = new UserLoginVo();
        BeanUtil.copyProperties(user, loginVo);
        return loginVo;

    }

    @Override
    public void modifyPassword(ChangePasswordRequest request) {
        Long loginId = StpUtil.getLoginIdAsLong();

        User user = this.getById(loginId);
        String password = user.getPassword();
        ThrowUtils.throwIf(PasswordEncoderUtil.verifyPassword(request.getPassword(), password), UserErrorCode.USER_NEW_PASSWORD_ERROR);
        user.setPassword(PasswordEncoderUtil.encryptPassword(request.getPassword()));
        boolean result = this.updateById(user);
        ThrowUtils.throwIf(!result, UserErrorCode.USER_CHANGE_PASSWORD_ERROR);
        StpUtil.logout(loginId);
    }

    @Override
    public UserLoginVo modifyAvatar(ChangeAvatarRequest request) {
        return null;
    }
}




