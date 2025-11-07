package com.judecodes.redbook.model.dto.user;

import com.judecodes.redbook.common.BaseRequest;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(description = "用户账号密码登录请求参数") // 替代 @ApiModel
public class LoginRequest extends BaseRequest {
    /**
     * 账号（用于账号密码登录）
     */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "账号错误")
    private String username;

    /**
     * 加密后的密码（BCrypt算法）
     */
    @NotBlank(message = "密码不能为空")
    private String password;
}
