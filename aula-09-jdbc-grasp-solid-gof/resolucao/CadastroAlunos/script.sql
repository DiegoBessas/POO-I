-- Execute este script no MySQL (Workbench, DBeaver ou linha de comando "mysql")
-- Equivalente ao "CREATE DATABASE" + "\c" que você já usa no psql.

CREATE DATABASE IF NOT EXISTS cadastro_alunos;

USE cadastro_alunos;

CREATE TABLE IF NOT EXISTS aluno (
    id INT AUTO_INCREMENT PRIMARY KEY,   -- equivalente ao SERIAL do PostgreSQL
    nome VARCHAR(100),
    endereco VARCHAR(150),
    telefone VARCHAR(20),
    cpf VARCHAR(20),
    tipo_sanguineo VARCHAR(3),
    fator_rh VARCHAR(2),
    curso VARCHAR(100),
    contato_emergencia VARCHAR(100),
    telefone_contato VARCHAR(20)
);

-- Consultas úteis para conferir se está tudo certo
-- (equivalentes ao que você faria com \dt e \d aluno no psql)
SHOW TABLES;
DESCRIBE aluno;
SELECT * FROM aluno;
