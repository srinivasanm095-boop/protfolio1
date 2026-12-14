CREATE DATABASE IF NOT EXISTS portfolio_db;
USE portfolio_db;  -- on managed hosting, replace with your database name

CREATE TABLE IF NOT EXISTS admin_users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(60) NOT NULL UNIQUE, password_hash VARCHAR(100) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
CREATE TABLE IF NOT EXISTS projects (
  id BIGINT AUTO_INCREMENT PRIMARY KEY, title VARCHAR(120) NOT NULL, description TEXT NOT NULL, technologies VARCHAR(255) NOT NULL,
  image_url VARCHAR(500), github_url VARCHAR(500), live_url VARCHAR(500),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
CREATE TABLE IF NOT EXISTS skills (
  id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(60) NOT NULL, category VARCHAR(60) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, UNIQUE (name, category));
CREATE TABLE IF NOT EXISTS education (
  id BIGINT AUTO_INCREMENT PRIMARY KEY, type VARCHAR(20) NOT NULL, title VARCHAR(150) NOT NULL, institution VARCHAR(200) NOT NULL,
  period VARCHAR(40), score VARCHAR(60),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, UNIQUE (title, institution),
  CHECK (type IN ('EDUCATION','EXPERIENCE')));
CREATE TABLE IF NOT EXISTS contact_messages (
  id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(150) NOT NULL, subject VARCHAR(150) NOT NULL,
  message TEXT NOT NULL, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);

INSERT IGNORE INTO skills (category, name) VALUES
('Languages','Java'),('Languages','Python'),('Languages','C'),('Languages','C++'),('Languages','JavaScript'),('Languages','HTML'),('Languages','CSS'),('Languages','SQL'),
('Frontend','React.js'),('Frontend','Bootstrap'),('Frontend','Responsive Design'),
('Backend','Spring Boot'),('Backend','Spring MVC'),('Backend','REST APIs'),('Backend','Hibernate'),('Backend','Spring Data JPA'),
('Database','MySQL'),('Tools','Git'),('Tools','GitHub'),('Tools','Postman'),('Tools','IntelliJ IDEA'),('Tools','VS Code');
INSERT IGNORE INTO education (type, title, institution, period, score) VALUES
('EDUCATION','B.Tech, Computer Science and Engineering','Mother Theresa Institute of Engineering and Technology','2024-2028','CGPA 8.8'),
('EDUCATION','Intermediate (12th)','Sri Chaitanya Junior College, Chittoor','2022-2024','87%'),
('EDUCATION','SSC (10th)','Kings English Medium School, Chittoor','2021-2022','85%'),
('EXPERIENCE','Java Full Stack Developer','Virtual internship',NULL,NULL),
('EXPERIENCE','Google AI-ML','Virtual internship',NULL,NULL),
('EXPERIENCE','The Joy of Computing using Python','NPTEL certification',NULL,NULL);
INSERT INTO projects (title, description, technologies)
SELECT 'Developer Portfolio','Full-stack portfolio with an admin dashboard and a contact form backed by MySQL.','React, Spring Boot, MySQL'
WHERE NOT EXISTS (SELECT 1 FROM projects);
