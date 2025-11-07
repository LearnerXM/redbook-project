package com.judecodes.redbook.model.enums;

import lombok.Getter;

@Getter
public enum SmsBizType {
    LOGIN_OR_REGISTRATION("登录注册","loginRegister"),
    MODIFY_PHONE("修改手机号","modifyPhone");
    private String text;
    private String type;

    SmsBizType(String text, String type) {
        this.text = text;
        this.type = type;
    }


}
