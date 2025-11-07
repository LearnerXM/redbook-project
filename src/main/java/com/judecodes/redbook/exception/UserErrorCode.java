package com.judecodes.redbook.exception;

import lombok.Getter;

@Getter
public enum UserErrorCode implements ErrorCode{


    USER_ALREADY_EXISTS("USER_ALREADY_EXISTS", "用户已存在"),
    USER_NOT_REGISTER_ERROR("USER_NOT_REGISTER_ERROR", "用户注册失败"),
    USER_CHANGE_PASSWORD_ERROR("USER_CHANGE_PASSWORD_ERROR", "用户修改密码失败"),
    USER_NOT_LOGIN_ERROR("USER_NOT_LOGIN_ERROR", "用户未登录"),
    USER_NEW_PASSWORD_ERROR("USER_NEW_PASSWORD_ERROR","新密码和旧密码重复"),
    USER_NOT_FOUND_ERROR("USER_NOT_FOUND_ERROR","用户不存在"),
    USER_NICKNAME_ERROR("USER_NICKNAME_ERROR","用户名修改失败"),
    USER_BIO_ERROR("USER_BIO_ERROR","用户简介修改失败"),
    USER_PHONE_ERROR("USER_PHONE_ERROR","用户手机号修改失败"),
    USER_PHONE_ALREADY_EXISTS("USER_PHONE_ALREADY_EXISTS","用户手机号已存在"),;

    /**
     * 状态码
     */
    private String code;

    /**
     * 信息
     */
    private String message;

    UserErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

}
