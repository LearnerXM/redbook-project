package com.judecodes.redbook.common;



public class ResultUtils {

    /**
     * 成功
     *
     * @param data 数据
     * @param <T>  数据类型
     * @return 响应
     */
    public static <T> BaseResponse<T> success(T data) {
        return new BaseResponse<>(true, "SUCCESS", "成功",data);
    }

    public static <T> BaseResponse<T> success() {
        return new BaseResponse<>(true, "SUCCESS", "成功",null);
    }


    /**
     * 失败
     *
     * @param errorCode 错误码
     * @return 响应
     */
    public static BaseResponse<?> error(String errorCode, String message) {
        return new BaseResponse<>(false,errorCode, message, null);
    }

    public static BaseResponse<?> error(String message) {
        return new BaseResponse<>( false,"SYSTEM_ERROR",message, null);
    }
}

