CREATE DATABASE library_db;
USE library_db;
DROP TABLE IF EXISTS books;

CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    published_year YEAR NOT NULL,
    price DECIMAL(10,2) NOT NULL
);