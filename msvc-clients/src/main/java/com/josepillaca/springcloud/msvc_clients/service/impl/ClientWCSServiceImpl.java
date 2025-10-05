package com.josepillaca.springcloud.msvc_clients.service.impl;

import java.util.List;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.josepillaca.springcloud.msvc_clients.entity.Client;
import com.josepillaca.springcloud.msvc_clients.model.User;
import com.josepillaca.springcloud.msvc_clients.service.ClientService;
 

@Service
@Primary
public class ClientWCSServiceImpl implements ClientService {
    @Autowired
    private WebClient.Builder webClient;

    @Override
    public List<Client> findAll() {
        return webClient.build()
            .get()
            .uri("http://msvc-users/api/users")
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .bodyToFlux(User.class)
            .map(user -> {
                Client client = new Client();
                client.setDni(user.dni());
                client.setNombres(user.nombres());
                client.setApellidos(user.apellido());
                client.setUsuario(user.nombres() + " " + user.apellido());
                client.setContrasenia(UUID.randomUUID().toString().substring(0, 8));  
                client.setPort(user.port());
                return client;
            })
            .collectList()
            .block();
    }
}