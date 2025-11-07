package com.judecodes.redbook.model.dto.user;

import com.judecodes.redbook.common.BaseRequest;
import lombok.Data;

@Data
public class FollowRequest extends BaseRequest {

    /**
     * 被关注者ID
     */
    private Long followUserId;

}
