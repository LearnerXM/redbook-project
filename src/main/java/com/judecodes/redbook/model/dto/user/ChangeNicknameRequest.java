package com.judecodes.redbook.model.dto.user;

import com.judecodes.redbook.common.BaseRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChangeNicknameRequest extends BaseRequest {


    /**
     * 用户昵称
     */
    @NotBlank(message = "用户名不能为空")
    private String nickname;


}
