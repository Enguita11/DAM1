-- Ejercicio 2 Restricciones
-- Creamos la base de datos
DROP DATABASE IF EXISTS restricciones;
CREATE DATABASE restricciones;

USE restricciones;

CREATE TABLE provincias (
	cod_provi NUMERIC(2) PRIMARY KEY,
	nombre VARCHAR(25) NOT NULL,
	pais VARCHAR(25),
	CONSTRAINT ck_prov_pais
	CHECK (pais IN ('España', 'Portugal', 'Italia'))
);

-- Insertar una provincia
INSERT INTO provincias VALUE (1, 'Ávila', 'España');

-- Creamos la tabla empresas
CREATE TABLE empresas ( 
	cod_empresa NUMERIC(2) PRIMARY KEY,
	nombre VARCHAR(25) NOT NULL DEFAULT 'empresa1',
	fecha_creacion DATE DEFAULT (CURRENT_DATE)
);

INSERT INTO empresas (cod_empresa, nombre)
VALUES (20, 'Alfa21 S.A.');

INSERT INTO empresas (cod_empresa)
VALUES (21);

CREATE TABLE continentes (
	cod_continente NUMERIC PRIMARY KEY,
	nombre VARCHAR(20) NOT NULL DEFAULT 'Europa'
);

CREATE TABLE alumnos (
	cod_alumno NUMERIC(3) PRIMARY KEY,
	nombre VARCHAR(21) NOT NULL,
	apellido VARCHAR(30) NOT NULL,
	curso NUMERIC,
	CONSTRAINT ck_curso
	CHECK
	fecha_matricula DATE DEFAULT (CURRENT_DATE)
);
