package com.judecodes.redbook.model.enums;

import lombok.Getter;

@Getter
public enum UserRoleEnum {
    ADMIN("管理员","admin"),
    USER("用户","user");

    private String name;
    private String value;
    UserRoleEnum(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public UserRoleEnum getUserRoleEnumByValue(String value) {
        if (value == null) {
            return null;
        }

        for (UserRoleEnum userRoleEnum : UserRoleEnum.values()) {
            if (userRoleEnum.getValue().equals(value))
                return userRoleEnum;
        }
        return null;
    }

}
