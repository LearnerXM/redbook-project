package com.judecodes.redbook.model.dto.sms;

import com.judecodes.redbook.common.BaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ValidCodeRequest extends BaseRequest {

    /**
     * 手机号（唯一，用于手机号登录）
     */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    /**
     * 验证码（唯一，用于手机号登录）
     */
    @NotBlank(message = "验证码不能为空")
    private String code;

    /**
     * 验证码类型（注册、登录、修改密码等）
     */
    @NotBlank(message = "验证码类型不能为空")
    private String bizType;
}