package com.pillacajose.springcloud.msvc_users.service;

import java.util.List;

import com.pillacajose.springcloud.msvc_users.entity.User;

  
public interface UserService {
 
    List<User> findAll();

}
