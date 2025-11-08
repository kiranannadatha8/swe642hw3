-- Team members: 
-- 1.	Anusha Gurram – G01514835
-- 2.	Bala Naga Tirumala Kiran Annadata – G01508483 

-- Creates the student_survey_db database and the surveys table with relevant columns.  
-- Adds indexes on email and date_of_survey for faster queries.


CREATE DATABASE IF NOT EXISTS student_survey_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE student_survey_db;

CREATE TABLE IF NOT EXISTS surveys (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    street VARCHAR(200) NOT NULL,
    city VARCHAR(100) NOT NULL,
    state CHAR(2) NOT NULL,
    zip VARCHAR(10) NOT NULL,
    telephone VARCHAR(25) NOT NULL,
    email VARCHAR(150) NOT NULL,
    date_of_survey DATE NOT NULL,
    liked_most VARCHAR(255),
    interest_source VARCHAR(50) NOT NULL,
    recommend_likelihood VARCHAR(50) NOT NULL,
    comments TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE INDEX idx_surveys_email ON surveys (email);
CREATE INDEX idx_surveys_date ON surveys (date_of_survey);
