package com.josepillaca.springcloud.msvc_clients.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "cliente")
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String dni;
    private Long userId; 

    @Transient
    private String nombres;   
    @Transient
    private String apellidos;  
    @Transient
    private String usuario;   
    @Transient
    private String contrasenia; 
    @Transient
    private int port; 
}