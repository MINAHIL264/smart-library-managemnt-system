CREATE DATABASE IF NOT EXISTS smart_library;
USE smart_library;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('Admin', 'Student') NOT NULL
);

CREATE TABLE IF NOT EXISTS books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    status ENUM('Available', 'Issued') DEFAULT 'Available'
);

CREATE TABLE IF NOT EXISTS transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT,
    username VARCHAR(50),
    issue_date DATE,
    return_date DATE,
    fine DECIMAL(10, 2) DEFAULT 0.0,
    FOREIGN KEY (book_id) REFERENCES books(book_id) ON DELETE CASCADE
);

INSERT INTO users (username, password, role) 
VALUES ('admin', 'admin123', 'Admin') 
ON DUPLICATE KEY UPDATE username=username;