package com.judecodes.redbook.exception;




public enum SmsErrorCode implements ErrorCode {


    SMS_SEND_ERROR("SMS_SEND_ERROR","短信发送失败"),
    SMS_SEND_LIMIT_ERROR("SMS_SEND_LIMIT_ERROR","短信发送超过限制"),
    SMS_CODE_EXPIRED("SMS_CODE_EXPIRED","短信验证码已过期"),
    SMS_CODE_ERROR("SMS_CODE_ERROR","短信验证码错误");

    /**
     * 状态码
     */
    private  String code;

    /**
     * 信息
     */
    private  String message;


    SmsErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    @Override
    public String getMessage() {
        return this.message;
    }

    @Override
    public String getCode() {
        return this.code;
    }
}
