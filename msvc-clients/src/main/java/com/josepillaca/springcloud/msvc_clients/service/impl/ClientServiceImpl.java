package com.josepillaca.springcloud.msvc_clients.service.impl;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.josepillaca.springcloud.msvc_clients.client.UserFeignClient;
import com.josepillaca.springcloud.msvc_clients.entity.Client;
import com.josepillaca.springcloud.msvc_clients.entity.User;
import com.josepillaca.springcloud.msvc_clients.repository.ClientRepository;
import com.josepillaca.springcloud.msvc_clients.service.ClientService;

@Service
public class ClientServiceImpl implements ClientService {

  @Autowired
  private ClientRepository clientRepository;

  @Autowired
  private UserFeignClient userFeignClient;

  @Override
  public List<Client> findAll() {
    return clientRepository.findAll()
        .stream()
        .map(client -> {
          User user = userFeignClient.findById(client.getUserId());

          client.setNombres(user.getNombres());
          client.setApellidos(user.getApellido());
          client.setUsuario(user.getNombres() + " " + user.getApellido());
       client.setContrasenia(UUID.randomUUID().toString().substring(0, 8));  
          
          return client;
        })
        .collect(Collectors.toList());
  }
}
