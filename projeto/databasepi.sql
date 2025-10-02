-- 1. CRIAR O BANCO DE DADOS (databasepi)
-- O IF NOT EXISTS evita erro caso o banco já exista.
CREATE DATABASE IF NOT EXISTS databasepi
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

-- 2. SELECIONAR O BANCO DE DADOS
-- É crucial usar este comando para garantir que a tabela seja criada no banco correto.
USE databasepi;

-- 3. CRIAR A TABELA PRODUTO
-- Esta tabela corresponde à sua Entidade Produto.java
CREATE TABLE IF NOT EXISTS produto (
    -- Chave Primária, Auto Incremento (ID)
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,

    -- Campos da entidade Produto
    nome VARCHAR(255) NOT NULL,
    preco DOUBLE NOT NULL,
    quantidade_estoque INT NOT NULL
);

-- 4. INSERIR ALGUNS DADOS INICIAIS (Opcional, mas útil para testes imediatos)
INSERT INTO produto (nome, preco, quantidade_estoque) VALUES
('Notebook Gamer', 4500.00, 10),
('Mouse Sem Fio', 75.50, 50),
('Monitor 24 polegadas', 999.90, 25);