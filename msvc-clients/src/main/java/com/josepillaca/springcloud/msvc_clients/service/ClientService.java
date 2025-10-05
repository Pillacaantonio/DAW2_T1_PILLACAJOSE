package com.josepillaca.springcloud.msvc_clients.service;

import java.util.List;

import com.josepillaca.springcloud.msvc_clients.entity.Client;

 
  
public interface ClientService {
    List<Client> findAll();
}
