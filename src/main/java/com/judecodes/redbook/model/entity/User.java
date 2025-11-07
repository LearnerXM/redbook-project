package com.judecodes.redbook.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;


/**
 * 用户基础信息表
 * @TableName user
 */
@TableName(value ="user")
@Data
public class User implements Serializable {
    /**
     * 用户唯一ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 账号（用于账号密码登录）
     */
    private String username;

    /**
     * 加密后的密码（BCrypt算法）
     */
    private String password;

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

    /**
     * 状态（0-禁用，1-正常）
     */
    private Integer status;

    /**
     * 用户角色（user-普通用户，admin-管理员）
     */
    private String role;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    //测试

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}