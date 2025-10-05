package com.pillacajose.springcloud.msvc_users.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pillacajose.springcloud.msvc_users.entity.User;

  
public interface UsersRepository extends JpaRepository<User, Long> {

}
