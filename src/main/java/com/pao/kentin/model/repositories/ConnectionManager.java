package com.pao.kentin.model.repositories;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/PaoKentin";
    private static final String USER = "root";
    private static final String PASSWORD = "admin";

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

/* 
CREATE DATABASE IF NOT EXISTS paokentin;
USE paokentin;

-- Tabela de Pão

CREATE TABLE IF NOT EXISTS pao (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    cor VARCHAR(50),
    tempo_preparo_minutos INT NOT NULL
);

-- Tabela de Fornada

CREATE TABLE IF NOT EXISTS fornada (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pao_id INT NOT NULL,
    data_hora_inicio TIMESTAMP NOT NULL,
    FOREIGN KEY (pao_id) REFERENCES pao(id) ON DELETE CASCADE
);*/