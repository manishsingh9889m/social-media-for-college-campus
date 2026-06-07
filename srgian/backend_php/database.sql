-- Create database if not exists
CREATE DATABASE IF NOT EXISTS srgian_db;
USE srgian_db;

-- Table for authorized directory of students, teachers, and authorities
CREATE TABLE IF NOT EXISTS authorised_directory (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_number VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);

-- Pre-populate some demo students
INSERT IGNORE INTO authorised_directory (id_number, email) VALUES 
('101', 'student@example.com'),
('102', 'student2@example.com'),
('T101', 'dummy2@test.com'),
('A101', 'dummy3@test.com');

-- Table for users
CREATE TABLE IF NOT EXISTS users (
    id VARCHAR(50) PRIMARY KEY,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL,
    avatar_url VARCHAR(255) NULL,
    bio TEXT NULL,
    department VARCHAR(100) NULL,
    id_number VARCHAR(50) NULL,
    followers_count INT DEFAULT 0,
    following_count INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table for feed posts
CREATE TABLE IF NOT EXISTS posts (
    id VARCHAR(50) PRIMARY KEY,
    user_id VARCHAR(50) NOT NULL,
    content TEXT NOT NULL,
    image_url VARCHAR(255) NULL,       -- Remains as media url
    media_type VARCHAR(20) DEFAULT 'image', -- 'image' or 'video'
    likes_count INT DEFAULT 0,
    comments_count INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Table for post tags (mentions)
CREATE TABLE IF NOT EXISTS post_tags (
    id INT AUTO_INCREMENT PRIMARY KEY,
    post_id VARCHAR(50) NOT NULL,
    tagged_user_id VARCHAR(50) NOT NULL,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE,
    FOREIGN KEY (tagged_user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Pre-populate some posts
INSERT IGNORE INTO users (id, email, password, name, role) VALUES 
('user1', 'dummy1@test.com', 'dummy', 'John Doe', 'STUDENT'),
('teacher1', 'dummy2@test.com', 'dummy', 'Dr. Smith', 'TEACHER'),
('auth1', 'dummy3@test.com', 'dummy', 'Admin Office', 'AUTHORITY');

INSERT IGNORE INTO posts (id, user_id, content, image_url, media_type, likes_count, comments_count) VALUES
('post1', 'user1', 'Just started my new semester! Excited for the Android Dev course. #Android #SRGian', 'https://picsum.photos/400/300?random=1', 'image', 24, 5),
('post2', 'teacher1', 'Reminder: The submission deadline for your assignments is tomorrow!', NULL, 'image', 45, 0),
('post3', 'auth1', 'College fest "Srijan 2024" dates are officially out! Register your teams at the student desk.', 'https://picsum.photos/400/300?random=2', 'image', 156, 32);

-- Table for study materials
CREATE TABLE IF NOT EXISTS materials (
    id VARCHAR(50) PRIMARY KEY,
    uploader_id VARCHAR(50) NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    file_url VARCHAR(255) NOT NULL,
    subject VARCHAR(100) NOT NULL,
    type VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (uploader_id) REFERENCES users(id) ON DELETE CASCADE
);

INSERT IGNORE INTO materials (id, uploader_id, title, description, file_url, subject, type) VALUES
('mat1', 'teacher1', 'Data Structures - Chapter 1', 'Introductory notes on Arrays and Linked Lists.', 'https://example.com/ds_ch1.pdf', 'Computer Science', 'PDF'),
('mat2', 'auth1', 'Exam Timetable Fall 2023', 'Final schedule for all departments.', 'https://example.com/timetable.pdf', 'General', 'Announcement'),
('mat3', 'teacher1', 'Advanced Mathematics Tutorial', 'Practice problems for Mid-terms.', 'https://example.com/math.pdf', 'Mathematics', 'Notes');

-- Table for chat messages
CREATE TABLE IF NOT EXISTS messages (
    id VARCHAR(50) PRIMARY KEY,
    sender_id VARCHAR(50) NOT NULL,
    receiver_id VARCHAR(50) NOT NULL,
    content TEXT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    -- In a real app we'd have foreign keys for sender/receiver pointing to users
);

-- We'll just generate IDs dynamically in PHP, but for mock, here's some data
INSERT IGNORE INTO messages (id, sender_id, receiver_id, content, is_read) VALUES
('msg1', 'peer1', 'me', 'Hey, are you coming to the seminar today?', TRUE),
('msg2', 'me', 'peer1', 'Yes, see you there! 😊', TRUE),
('msg3', 'peer1', 'me', 'Can you bring the notes?', FALSE);
