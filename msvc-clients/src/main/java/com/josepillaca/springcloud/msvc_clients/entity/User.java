package com.josepillaca.springcloud.msvc_clients.entity;

import lombok.Data;

@Data
public class User {
    private Long id;
    private String dni;
    private String nombres;
    private String apellido;
}