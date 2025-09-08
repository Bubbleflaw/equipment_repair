package com.oamic.xiaomi.springboot_demo.controller;

import com.oamic.xiaomi.springboot_demo.controller.req.UserUpdateReq;
import com.oamic.xiaomi.springboot_demo.entity.User;
import com.oamic.xiaomi.springboot_demo.service.impl.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.server.PortInUseException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author hwq
 * @createTime 2025/9/8
 * @describe
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    @Autowired
    private UserServiceImpl userService;

    @RequestMapping("/get-by-id/{id}")
    public User getUserById(@PathVariable("id") Long id){
        User user = userService.getById(id);
        return user;
    }

    @GetMapping("/list")
    public List<User> list(){
        List<User> users = userService.listByAll();
        return users;
    }

    @PostMapping("/add")
    public Boolean add(@RequestBody User user){
        return userService.save(user);
    }

    @PutMapping("/update")
    public Boolean update(@RequestBody UserUpdateReq requst){
        User user = new User();
        BeanUtils.copyProperties(requst, user);
        return userService.updateById(user);
    }

/**
 * API endpoint for deleting a resource by its ID
 *
 * @param id the unique identifier of the resource to be deleted
 * @return Boolean indicating whether the deletion was successful (true) or not (false)
 */
    @PostMapping("/delete/{id}")    // HTTP DELETE mapping for the endpoint with path variable id
    public Boolean delete(@PathVariable("id") Long id){    // Method to handle resource deletion, takes id as path variable
        return userService.removeById(id);    // Call the service method to remove the entity by its ID
    }
}
