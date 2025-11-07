package com.judecodes.redbook.model.enums;

import lombok.Getter;

@Getter
public enum SmsUse {
    SMS_UN_USE("SMS_UN_USE",0),
    SMS_USED("SMS_USED",1);

    private String text;
    private Integer used;

    SmsUse(String text, Integer used) {
        this.text = text;
        this.used = used;
    }
}
