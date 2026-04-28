
-- 1. Crear la base de datos si no existe
-- Se usa utf8mb4 para soporte completo de caracteres Unicode
CREATE DATABASE IF NOT EXISTS clientes_db
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_general_ci;

USE clientes_db;

-- 2. Crear la tabla Cliente
-- Almacena la información de los clientes registrados en el sistema
-- NroID es la clave primaria y Usuario debe ser único
CREATE TABLE IF NOT EXISTS Cliente (
    TipoID            VARCHAR(20)  NOT NULL,
    NroID             VARCHAR(30)  NOT NULL PRIMARY KEY,
    Nombre            VARCHAR(50)  NOT NULL,
    Apellido          VARCHAR(50)  NOT NULL,
    Usuario           VARCHAR(50)  NOT NULL UNIQUE,
    Contraseña        VARCHAR(100) NOT NULL,
    NoCelular         VARCHAR(20),
    CorreoElectronico VARCHAR(100)
);

-- 3. Insertar datos de prueba
-- Estos registros permiten verificar el funcionamiento del sistema de autenticación
INSERT INTO Cliente (TipoID, NroID, Nombre, Apellido, Usuario, Contraseña, NoCelular, CorreoElectronico) VALUES
    ('CC', '1001', 'Juan', 'Pérez', 'jperez', 'clave123', '3001234567', 'juan@correo.com'),
    ('CC', '1002', 'María', 'López', 'mlopez', 'clave456', '3009876543', 'maria@correo.com'),
    ('TI', '2001', 'Carlos', 'García', 'cgarcia', 'clave789', '3005551234', 'carlos@correo.com');
