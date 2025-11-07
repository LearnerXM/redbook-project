package com.judecodes.redbook.model.vo.user;

import com.judecodes.redbook.common.BaseRequest;
import lombok.Data;


@Data
public class UserLoginVo extends BaseRequest {
    /**
     * 账号（用于账号密码登录）
     */
    private String username;


    /**
     * 手机号（唯一，用于手机号登录）
     */
    private String phone;

    /**
     * 用户昵称
     */
    private String nickname;

    /**
     * 头像URL
     */
    private String avatar;

    /**
     * 个人简介
     */
    private String bio;

}
