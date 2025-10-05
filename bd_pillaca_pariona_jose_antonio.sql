DROP DATABASE IF EXISTS db_examenLP1;
CREATE DATABASE db_examenLP1;

USE db_examenLP1;



CREATE TABLE usuario (
  id INT AUTO_INCREMENT NOT NULL,
  dni VARCHAR(10) NULL,
  nombres VARCHAR(100) NULL,
  apellido VARCHAR(100) NULL,
  nacimiento TIMESTAMP NULL,
  CONSTRAINT usuario_pk PRIMARY KEY (id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;



CREATE TABLE cliente (
  id INT AUTO_INCREMENT NOT NULL,
  usuario INT NOT NULL, 
  dni VARCHAR(10) NULL,
  nombres VARCHAR(100) NULL,
  apellido VARCHAR(100) NULL,
  CONSTRAINT cliente_pk PRIMARY KEY (id),
  CONSTRAINT cliente_usuario_fk FOREIGN KEY (usuario)
    REFERENCES usuario(id)
    ON DELETE CASCADE
    ON UPDATE CASCADE
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

 

INSERT INTO usuario (dni, nombres, apellido, nacimiento) VALUES
('12345678', 'Carlos', 'Ramírez', '1990-05-12 00:00:00'),
('87654321', 'María', 'Gómez', '1988-10-23 00:00:00'),
('45678912', 'Luis', 'Pérez', '1995-07-14 00:00:00'),
('11223344', 'Ana', 'Torres', '1992-01-08 00:00:00'),
('99887766', 'José', 'Fernández', '1985-03-30 00:00:00');

 
INSERT INTO cliente (usuario, dni, nombres, apellido) VALUES
(1, '12345678', 'Carlos', 'Ramírez'),
(2, '87654321', 'María', 'Gómez'),
(3, '45678912', 'Luis', 'Pérez'),
(4, '11223344', 'Ana', 'Torres'),
(5, '99887766', 'José', 'Fernández');
