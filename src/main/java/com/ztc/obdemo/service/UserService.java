package com.ztc.obdemo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ztc.obdemo.entity.User;
import java.util.List;

public interface UserService extends IService<User> {

    List<User> getUsersByAge(Integer age);

    List<User> getActiveUsers();

    User getUserByEmail(String email);

    boolean updateUserStatus(Long id, Integer status);
}