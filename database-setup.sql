-- Script SQL para criar o banco de dados SQLite
-- Autor: Suelen
-- Data: 01/12/2025

-- Nota: O SQLite cria o banco automaticamente ao conectar
-- Este script é apenas para referência da estrutura

-- Criar a tabela de clientes
CREATE TABLE IF NOT EXISTS tb_cliente (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    codigo TEXT NOT NULL UNIQUE,
    nome TEXT NOT NULL
);

-- Inserir dados de exemplo (opcional)
-- INSERT INTO tb_cliente (codigo, nome) VALUES ('00', 'Cliente Exemplo');

-- Verificar a estrutura da tabela
.schema tb_cliente
