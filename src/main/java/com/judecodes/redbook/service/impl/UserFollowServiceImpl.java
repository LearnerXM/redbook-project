package com.judecodes.redbook.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.judecodes.redbook.model.entity.UserFollow;
import com.judecodes.redbook.service.UserFollowService;
import com.judecodes.redbook.mapper.UserFollowMapper;
import org.springframework.stereotype.Service;

/**
* @author Lip
* @description 针对表【user_follow(用户关注关系表)】的数据库操作Service实现
* @createDate 2025-11-07 13:09:26
*/
@Service
public class UserFollowServiceImpl extends ServiceImpl<UserFollowMapper, UserFollow>
    implements UserFollowService{

}




