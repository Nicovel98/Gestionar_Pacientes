CREATE DATABASE IF NOT EXISTS SistemaClinico;
USE SistemaClinico;

CREATE TABLE pacientes (
    id INT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    edad INT CHECK (edad >= 0 AND edad <= 120),
    clinica VARCHAR(100) NOT NULL
);