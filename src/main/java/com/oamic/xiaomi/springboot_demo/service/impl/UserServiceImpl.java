package com.oamic.xiaomi.springboot_demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.oamic.xiaomi.springboot_demo.entity.User;
import com.oamic.xiaomi.springboot_demo.mapper.UserMapper;
import com.oamic.xiaomi.springboot_demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author hwq
 * @createTime 2025/9/8
 * @describe
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>  implements UserService{  // Implementation of UserService interface

    @Override
    public List<User> listByAll() {  // Method to get all users
        return  baseMapper.list();// Returns an empty list of users
    }

    @Override
    public User getById(Long id) {
        return baseMapper.selectById(id);
    }
}
