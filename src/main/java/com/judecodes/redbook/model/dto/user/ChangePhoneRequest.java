package com.judecodes.redbook.model.dto.user;

import com.judecodes.redbook.common.BaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ChangePhoneRequest extends BaseRequest {
    /**
     * 手机号
     */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;
    /**
     * 验证码
     */
    @NotBlank(message = "验证码不能为空")
    private String code;

}
