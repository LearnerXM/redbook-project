package com.judecodes.redbook.model.dto.user;

import com.judecodes.redbook.common.BaseRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChangePasswordRequest extends BaseRequest {

    @NotBlank(message = "密码不能为空")
    private String password;
}
