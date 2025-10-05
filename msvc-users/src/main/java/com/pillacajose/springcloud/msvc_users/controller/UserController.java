package com.pillacajose.springcloud.msvc_users.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pillacajose.springcloud.msvc_users.entity.User;
import com.pillacajose.springcloud.msvc_users.service.UserService;

@RestController
@RequestMapping("api/users")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping
    public ResponseEntity<List<User>> listar(){
        return ResponseEntity.ok(userService.findAll());
    }

}
