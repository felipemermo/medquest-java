CREATE DATABASE IF NOT EXISTS medquest;
USE medquest;

CREATE TABLE usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    perfil VARCHAR(30) NOT NULL
);

CREATE TABLE equipe (
    id_equipe INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT
);

CREATE TABLE projeto (
    id_projeto INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    status VARCHAR(30),
    data_inicio DATE,
    data_fim DATE
);

CREATE TABLE tarefa (
    id_tarefa INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    descricao TEXT,
    status VARCHAR(30),
    pontos INT,
    id_projeto INT,
    id_usuario INT,
    FOREIGN KEY (id_projeto) REFERENCES projeto(id_projeto),
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);

CREATE TABLE pontuacao (
    id_pontuacao INT AUTO_INCREMENT PRIMARY KEY,
    pontos INT NOT NULL,
    id_usuario INT,
    data_registro DATE,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);
