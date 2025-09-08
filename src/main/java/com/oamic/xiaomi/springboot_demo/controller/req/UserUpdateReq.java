package com.oamic.xiaomi.springboot_demo.controller.req;

import lombok.Data;

/**
 * @author hwq
 * @createTime 2025/9/8
 * @describe
 */
@Data
public class UserUpdateReq {
    private Long id;
    private String userName;
    private String password;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
