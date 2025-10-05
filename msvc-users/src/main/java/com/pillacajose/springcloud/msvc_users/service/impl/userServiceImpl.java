package com.pillacajose.springcloud.msvc_users.service.impl;

import java.util.List;
import java.util.stream.Collectors;

 import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.stereotype.Service;

import com.pillacajose.springcloud.msvc_users.entity.User;
import com.pillacajose.springcloud.msvc_users.repository.UsersRepository;
import com.pillacajose.springcloud.msvc_users.service.UserService;

import org.springframework.core.env.Environment;
 
  
@Service
public class userServiceImpl implements UserService {

    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private Environment environment;

    @Override
    public List<User> findAll() {
       return ((List<User>) usersRepository.findAll().stream().map(users ->{
         users.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
         return users;
        }).collect(Collectors.toList()));
    }

 
}
