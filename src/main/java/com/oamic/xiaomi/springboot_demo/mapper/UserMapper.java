package com.oamic.xiaomi.springboot_demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.oamic.xiaomi.springboot_demo.entity.User;

import java.util.List;

/**
 * @author hwq
 * @createTime 2025/9/8
 * @describe
 */
public interface UserMapper extends BaseMapper<User> {
    User getUserById(Long id);

    List<User> list();
}
