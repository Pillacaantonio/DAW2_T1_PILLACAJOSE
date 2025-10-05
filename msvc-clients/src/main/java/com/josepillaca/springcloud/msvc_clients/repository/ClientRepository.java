package com.josepillaca.springcloud.msvc_clients.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.josepillaca.springcloud.msvc_clients.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
