package com.codeup.service;

public class SQL {
    /*
    * USE rogelis;

CREATE TABLE usuarios (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL UNIQUE,
  telefono VARCHAR(30),
  create_at TIMESTAMP,
  update_at TIMESTAMP
);

CREATE TABLE vehiculos (
  id INT AUTO_INCREMENT PRIMARY KEY,
  tipo VARCHAR(20) NOT NULL CHECK (tipo IN ('AUTO','BICICLETA')),
  marca VARCHAR(60) NOT NULL,
  modelo VARCHAR(60) NOT NULL,
  placa VARCHAR(20),
  disponible BOOLEAN NOT NULL DEFAULT TRUE,
  create_at TIMESTAMP,
  update_at TIMESTAMP
);

CREATE TABLE alquileres (
  id INT AUTO_INCREMENT PRIMARY KEY,
  usuario_id INT NOT NULL REFERENCES usuarios(id),
  vehiculo_id INT NOT NULL REFERENCES vehiculos(id),
  fecha_inicio TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  fecha_fin TIMESTAMP,
  km_recorridos DECIMAL(10,2),
  costo_total DECIMAL(12,2),
  create_at TIMESTAMP,
  update_at TIMESTAMP
);
0
SELECT * FROM usuarios;
SELECT * FROM vehiculos;
SELECT * FROM alquileres;

SELECT * FROM vehiculos WHERE tipo IN ('AUTO') AND id = 2;
SELECT * FROM vehiculos WHERE tipo IN ('AUTO');

UPDATE vehiculos SET marca = 'COROLLA', modelo = '1999', placa = 'AEIO7', disponible = true WHERE id = 6;

DELETE FROM vehiculo WHERE tipo IN ('AUTO') AND id = 6;*/
}
