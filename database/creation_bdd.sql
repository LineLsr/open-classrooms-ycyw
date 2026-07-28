CREATE DATABASE ycyw_chat_poc CHARACTER SET utf8mb4;

USE ycyw_chat_poc;

CREATE TABLE conversation_support (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    client_pseudo VARCHAR(255),
    statut VARCHAR(255),
    date_creation DATETIME(6)
);

CREATE TABLE message_support (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    conversation_id BIGINT NOT NULL,
    expediteur VARCHAR(255),
    contenu VARCHAR(255),
    date_envoi DATETIME(6),
    FOREIGN KEY (conversation_id) REFERENCES conversation_support(id)
);
