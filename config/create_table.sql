use red_book;

CREATE TABLE `user`
(
    `id`         bigint                 NOT NULL AUTO_INCREMENT COMMENT '用户唯一ID',
    `username`   varchar(50)            NOT NULL COMMENT '账号（用于账号密码登录）',
    `password`   varchar(100)           NOT NULL COMMENT '加密后的密码（BCrypt算法）',
    `phone`      varchar(20)                     DEFAULT NULL COMMENT '手机号（唯一，用于手机号登录）',
    `nickname`   varchar(50)            NOT NULL COMMENT '用户昵称',
    `avatar`     varchar(255)                    DEFAULT NULL COMMENT '头像URL',
    `bio`        text COMMENT '个人简介',
    `status`     tinyint                NOT NULL DEFAULT 1 COMMENT '状态（0-禁用，1-正常）',
    `role`       varchar(20) default 'user' NOT NULL DEFAULT 'user' COMMENT '用户角色（user-普通用户，admin-管理员）',
    `created_at` TIMESTAMP               NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP               NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    UNIQUE KEY `uk_phone` (`phone`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='用户基础信息表';

CREATE TABLE `sms_verify_code` (
                                   `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
                                   `phone` varchar(20) NOT NULL COMMENT '手机号',
                                   `code` varchar(10) NOT NULL COMMENT '验证码（如6位数字）',
                                   `expire_time` TIMESTAMP NOT NULL COMMENT '过期时间（如5分钟后）',
                                   `used` tinyint NOT NULL DEFAULT 0 COMMENT '是否已使用（0-未使用，1-已使用）',
                                   `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                   PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='短信验证码存储表';

CREATE TABLE `user_follow`
(
    `id`             bigint   NOT NULL AUTO_INCREMENT COMMENT '关系ID',
    `user_id`        bigint   NOT NULL COMMENT '关注者ID',
    `follow_user_id` bigint   NOT NULL COMMENT '被关注者ID',
    `created_at`     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_follow` (`user_id`, `follow_user_id`) COMMENT '防止重复关注',
    KEY `idx_follow_user` (`follow_user_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='用户关注关系表';


CREATE TABLE `post`
(
    `id`            bigint   NOT NULL AUTO_INCREMENT COMMENT '帖子ID',
    `user_id`       bigint   NOT NULL COMMENT '发布者ID',
    `content`       text     NOT NULL COMMENT '文字内容',
    `is_public`     tinyint  NOT NULL DEFAULT 1 COMMENT '是否公开（1-公开，0-仅自己可见）',
    `like_count`    int      NOT NULL DEFAULT 0 COMMENT '点赞数（冗余）',
    `comment_count` int      NOT NULL DEFAULT 0 COMMENT '评论数（冗余）',
    `collect_count` int      NOT NULL DEFAULT 0 COMMENT '收藏数（冗余）',
    `is_deleted`    tinyint  NOT NULL DEFAULT 0 COMMENT '逻辑删除（0-正常，1-已删除）',
    `created_at`    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at`    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_created_at` (`created_at`),
    KEY `idx_is_deleted` (`is_deleted`) COMMENT '查询时过滤已删除数据'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='帖子表';

CREATE TABLE `post_image`
(
    `id`         bigint       NOT NULL AUTO_INCREMENT COMMENT '图片ID',
    `post_id`    bigint       NOT NULL COMMENT '关联帖子ID',
    `image_url`  varchar(255) NOT NULL COMMENT '图片URL',
    `sort`       int          NOT NULL DEFAULT 0 COMMENT '排序（0-第一张）',
    `created_at` TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_post_id` (`post_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='帖子图片表';

CREATE TABLE `post_like`
(
    `id`         bigint   NOT NULL AUTO_INCREMENT COMMENT '点赞ID',
    `user_id`    bigint   NOT NULL COMMENT '点赞用户ID',
    `post_id`    bigint   NOT NULL COMMENT '被点赞帖子ID',
    `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_post` (`user_id`, `post_id`) COMMENT '防止重复点赞'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='帖子点赞表';

CREATE TABLE `post_comment`
(
    `id`         bigint   NOT NULL AUTO_INCREMENT COMMENT '评论ID',
    `post_id`    bigint   NOT NULL COMMENT '关联帖子ID',
    `user_id`    bigint   NOT NULL COMMENT '评论用户ID',
    `content`    text     NOT NULL COMMENT '评论内容',
    `is_deleted` tinyint  NOT NULL DEFAULT 0 COMMENT '逻辑删除（0-正常，1-已删除）',
    `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_post_id` (`post_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_is_deleted` (`is_deleted`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='帖子评论表';

CREATE TABLE `post_collect`
(
    `id`         bigint   NOT NULL AUTO_INCREMENT COMMENT '收藏ID',
    `user_id`    bigint   NOT NULL COMMENT '收藏用户ID',
    `post_id`    bigint   NOT NULL COMMENT '被收藏帖子ID',
    `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_post` (`user_id`, `post_id`) COMMENT '防止重复收藏',
    KEY `idx_user_id` (`user_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='帖子收藏表';


