package com.judecodes.redbook.model.dto.file;

import com.judecodes.redbook.common.BaseRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UploadAvatarRequest extends BaseRequest {

    /**
     * 头像URL
     */
    @NotBlank(message = "头像不能为空")
    private String avatar;


}
