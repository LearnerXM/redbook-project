package com.judecodes.redbook.exception;

import cn.dev33.satoken.exception.NotLoginException;
import com.judecodes.redbook.common.BaseResponse;
import com.judecodes.redbook.common.ResultUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BizException.class)
    public BaseResponse<?> businessExceptionHandler(BizException e) {
        log.error("BusinessException", e);
        return ResultUtils.error(e.getErrorCode().getCode(),e.getErrorCode().getMessage());
    }

    @ExceptionHandler(NotLoginException.class)
    public BaseResponse<?> saTokenExceptionHandler(RuntimeException e) {
        log.error("RuntimeException", e);
        return ResultUtils.error(UserErrorCode.USER_NOT_LOGIN_ERROR.getCode(), UserErrorCode.USER_NOT_LOGIN_ERROR.getMessage());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public BaseResponse<?> methodArgumentNotValidException(MethodArgumentNotValidException  e) {
        log.error("MethodArgumentNotValidException ", e);
        return ResultUtils.error(BizErrorCode.PARAMS_VALID_ERROR.getCode(),e.getBindingResult().getFieldError().getDefaultMessage());
    }
    @ExceptionHandler(Exception.class)
    public BaseResponse<?> exceptionHandler(Exception e) {
        log.error("RuntimeException", e);
        return ResultUtils.error(e.getMessage());
    }

}

