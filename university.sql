-- ============================================
--   DATABASE : university
--   PROJECT  : Gestion Étudiants & Cours
--   AUTHOR   : Oumaima
--   DATE     : 2025
-- ============================================

-- Si la base existe déjà : on la supprime
DROP DATABASE IF EXISTS university;

-- Création de la base
CREATE DATABASE university
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE university;

-- ============================================
-- TABLE : student
-- ============================================
CREATE TABLE student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE
);

-- ============================================
-- TABLE : course
-- ============================================
CREATE TABLE course (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL
);

-- ============================================
-- TABLE : enrollment (Many-to-Many)
-- ============================================
CREATE TABLE enrollment (
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    PRIMARY KEY (student_id, course_id),

    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id) REFERENCES student(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id) REFERENCES course(id)
        ON DELETE CASCADE
);

-- ============================================
-- Données de test (optionnel)
-- ============================================

INSERT INTO student(name, email) VALUES
('Oumaima', 'oumaima@example.com'),
('Adam', 'adam@example.com'),
('Khadija', 'khadija@example.com');

INSERT INTO course(title) VALUES
('Java Programming'),
('Database Systems'),
('Networks Fundamentals');

INSERT INTO enrollment(student_id, course_id) VALUES
(1, 1),
(1, 2),
(2, 1),
(3, 3);

-- ============================================
-- FIN DU FICHIER SQL
-- ============================================
