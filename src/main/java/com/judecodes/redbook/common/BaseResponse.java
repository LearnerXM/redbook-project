package com.judecodes.redbook.common;


import lombok.Data;

import java.io.Serializable;

@Data
public class BaseResponse<T> implements Serializable {

    private String code;

    private T data;

    private Boolean success;

    private String message;


    public BaseResponse(Boolean success, String code, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.code = code;
    }

}

