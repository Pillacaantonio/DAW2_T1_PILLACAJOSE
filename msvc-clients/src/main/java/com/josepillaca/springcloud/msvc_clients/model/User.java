package com.josepillaca.springcloud.msvc_clients.model;

import java.sql.Date;

public record User(
    Long id,
    String dni,
    String nombres,
    String apellido,
    Date nacimiento,
    int port
) {}
 