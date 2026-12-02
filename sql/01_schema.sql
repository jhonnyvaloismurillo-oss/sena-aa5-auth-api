-- Base independiente del proyecto formativo.
CREATE DATABASE IF NOT EXISTS sena_auth_caso CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE sena_auth_caso;
CREATE TABLE IF NOT EXISTS usuarios (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
 usuario VARCHAR(100) NOT NULL UNIQUE,
 password_hash VARCHAR(60) NOT NULL
);
