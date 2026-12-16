CREATE DATABASE IF NOT EXISTS exercise04_jdbc_db;

USE exercise04_jdbc_db;

CREATE TABLE livros (
	id INT AUTO_INCREMENT PRIMARY KEY,
	titulo VARCHAR(120) NOT NULL,
	autor VARCHAR(100) NOT NULL,
	ano_publicacao INT
);
