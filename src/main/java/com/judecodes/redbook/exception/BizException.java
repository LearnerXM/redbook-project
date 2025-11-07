package com.judecodes.redbook.exception;

import lombok.Getter;

@Getter
public class BizException extends RuntimeException {

    /**
     * 错误码
     */
    private ErrorCode errorCode;



    public BizException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }



}