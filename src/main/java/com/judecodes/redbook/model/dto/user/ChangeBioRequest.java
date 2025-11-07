package com.judecodes.redbook.model.dto.user;

import com.judecodes.redbook.common.BaseRequest;
import lombok.Data;

@Data
public class ChangeBioRequest extends BaseRequest {

    /**
     * 个人简介
     */
    private String bio;

}
