package com.oamic.xiaomi.springboot_demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.oamic.xiaomi.springboot_demo.entity.User;

import java.util.List;

/**
 * @author hwq
 * @createTime 2025/9/8
 * @describe
 */

public interface UserService extends IService<User> {
    /**
     * 查询全部用户
     */
    List<User> listByAll();

    /**
     * 根据id查询用户
     */
    User getById(Long id);
}
