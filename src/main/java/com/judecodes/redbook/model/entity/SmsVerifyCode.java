package com.judecodes.redbook.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;


/**
 * 短信验证码存储表
 * @TableName sms_verify_code
 */
@TableName(value ="sms_verify_code")
@Data
public class SmsVerifyCode implements Serializable {
    /**
     * ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 验证码（如6位数字）
     */
    private String code;

    /**
     * 业务类型（login/register）
     */
    private String bizType;

    /**
     * 过期时间（如5分钟后）
     */
    private LocalDateTime expireTime;

    /**
     * 是否已使用（0-未使用，1-已使用）
     */
    private Integer used;

    private LocalDateTime createdAt;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}