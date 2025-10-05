package com.josepillaca.springcloud.msvc_clients.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.josepillaca.springcloud.msvc_clients.entity.User;

 
@FeignClient(name = "msvc-users")
public interface UserFeignClient {

    @GetMapping("api/users")
    public ResponseEntity<List<User>> listar();

    @GetMapping("/api/users/{id}")
    User findById(@PathVariable Long id);
}
