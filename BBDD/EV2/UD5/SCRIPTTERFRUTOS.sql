-- Ejercicio 1 - TERFRUTOS
-- Nombre: Hector

-- CREAMOS LA BASE DE DATOS
DROP DATABASE terfrutos;

CREATE DATABASE terfrutos
CHARACTER SET utf8mb4 
COLLATE utf8mb4_es_0900_ai_ci;

-- Posicionar en la BD
USE terfrutos;

-- Creamos la tabla TIENDAS
CREATE TABLE tienda (
	numero_tienda NUMERIC(2) PRIMARY KEY,
	direccion VARCHAR(100),
	cp_tienda CHAR(5),
	telefono CHAR(9)
);

-- CREAMOS LA TABLA VENDEDORES
CREATE TABLE vendedores (
	nif CHAR(12) PRIMARY KEY,
	nombre VARCHAR(90),
	domicilio VARCHAR(100),
	cp_vendedor CHAR(5),
	ciudad VARCHAR(20),
	telefono CHAR(9),
	fecha_nacimiento DATE,
	estado_civil VARCHAR(20),
	numero_hijos SMALLINT,
	numero_tienda NUMERIC(2),
	CONSTRAINT fk_vendedor_tienda 
	FOREIGN KEY (numero_tienda) 
	REFERENCES tienda (numero_tienda)
	ON DELETE SET NULL ON UPDATE CASCADE
);

-- Modificación de la tabla vendedores
ALTER TABLE vendedores ADD COLUMN 
minusvalia ENUM('S', 'N') AFTER numero_hijos;

ALTER TABLE vendedores ADD COLUMN 
sueldo DECIMAL(8,2) AFTER minusvalia;

ALTER TABLE vendedores 
MODIFY estado_civil CHAR(1);