CREATE DATABASE IF NOT EXISTS movetrack_db;
USE movetrack_db;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

INSERT IGNORE INTO users (username, password) VALUES ('demo', 'demo123');

CREATE TABLE IF NOT EXISTS activities (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    duration_minutes INT NOT NULL,
    calories INT NOT NULL DEFAULT 0,
    activity_date DATE NOT NULL,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO activities (title, category, duration_minutes, calories, activity_date, notes) VALUES
('Jalan Pagi', 'Walking', 30, 140, CURDATE(), 'Keliling komplek'),
('Lari Sore', 'Running', 45, 380, CURDATE(), 'Pace santai');
