package com.judecodes.redbook.exception;

import lombok.Getter;

@Getter
public enum BizErrorCode implements ErrorCode{


    PARAMS_ERROR("PARAMS_ERROR", "请求参数错误"),
    NOT_LOGIN_ERROR("NOT_LOGIN_ERROR", "未登录"),
    NO_AUTH_ERROR("NO_AUTH_ERROR", "无权限"),
    NOT_FOUND_ERROR("NOT_FOUND_ERROR", "请求数据不存在"),
    FORBIDDEN_ERROR("FORBIDDEN_ERROR", "禁止访问"),
    SYSTEM_ERROR("SYSTEM_ERROR", "系统内部异常"),
    OPERATION_ERROR("OPERATION_ERROR", "操作失败"),
    PARAMS_VALID_ERROR("PARAMS_VALID_ERROR", "参数校验失败"),;


    /**
     * 状态码
     */
    private String code;

    /**
     * 信息
     */
    private String message;

    BizErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

}
