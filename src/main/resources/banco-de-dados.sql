-- ============================================================
-- banco-de-dados.sql
-- ------------------------------------------------------------
-- Script criado manual para no Workbench as tabelas no MySQL.

-- ============================================================

CREATE DATABASE IF NOT EXISTS portfolio_ana
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE portfolio_ana;

-- ---------- Tabela de comentários ----------
CREATE TABLE IF NOT EXISTS comentarios (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome          VARCHAR(60)  NOT NULL,
    texto         VARCHAR(500) NOT NULL,
    data_criacao  DATETIME     NOT NULL,
    data_edicao   DATETIME     NULL
) ENGINE = InnoDB;

-- ---------- Tabela de projetos ----------
CREATE TABLE IF NOT EXISTS projetos (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo              VARCHAR(100) NOT NULL,
    descricao           VARCHAR(600) NOT NULL,
    tecnologias         VARCHAR(200),
    link_repositorio    VARCHAR(255),
    link_demonstracao   VARCHAR(255)
) ENGINE = InnoDB;

-- ---------- Dados de exemplo (opcional) ----------
INSERT INTO comentarios (nome, texto, data_criacao) VALUES
('Visitante', 'Que portfólio lindo e cheio de conteúdo, parabéns! 🦋', NOW());

INSERT INTO projetos (titulo, descricao, tecnologias, link_repositorio) VALUES
('Sistema de Cadastro com CRUD em Java',
 'Aplicação de cadastro completo usando arquitetura em camadas e persistência em MySQL.',
 'Java, Spring Boot, MySQL, Maven',
 'https://github.com/CahMuniz');
