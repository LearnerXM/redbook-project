package com.judecodes.redbook.exception;

import lombok.Getter;

@Getter
public enum AuthErrorCode implements ErrorCode{


    PASSWORD_ERROR("PASSWORD_ERROR", "密码错误，请重新输入"),
    USERNAME_ERROR("USERNAME_ERROR", "账号不存在");

    /**
     * 状态码
     */
    private String code;

    /**
     * 信息
     */
    private String message;

    AuthErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
