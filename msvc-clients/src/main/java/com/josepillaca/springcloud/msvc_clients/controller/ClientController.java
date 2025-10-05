package com.josepillaca.springcloud.msvc_clients.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
 import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.josepillaca.springcloud.msvc_clients.entity.Client;
import com.josepillaca.springcloud.msvc_clients.service.ClientService;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
    @Autowired
    @Qualifier("clientWCSServiceImpl")
    private ClientService clientService;
    
    @GetMapping
    public ResponseEntity<List<Client>> list(){
        return ResponseEntity.ok(clientService.findAll());
    }

}
