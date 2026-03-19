CREATE DATABASE IF NOT EXISTS cliniquepu;
USE cliniquepu;

-- Table des utilisateurs (Admin, Medecins, Réceptionnistes)
CREATE TABLE utilisateurs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    login VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL, -- Stockage du hash BCrypt
    role VARCHAR(20) NOT NULL
);

-- Table des patients
CREATE TABLE patients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    date_naissance DATE,
    sexe VARCHAR(10),
    telephone VARCHAR(20),
    adresse TEXT,
    groupe_sanguin VARCHAR(5),
    antecedents_medicaux TEXT
);

-- Table des rendez-vous
CREATE TABLE rendez_vous (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT,
    medecin_id BIGINT,
    date_heure DATETIME NOT NULL,
    statut VARCHAR(20) DEFAULT 'PROGRAMME',
    FOREIGN KEY (patient_id) REFERENCES patients(id),
    FOREIGN KEY (medecin_id) REFERENCES utilisateurs(id)
);
CREATE TABLE medecins(
id BIGINT PRIMARY KEY AUTO_INCREMENT,
nom VARCHAR(100),
prenom VARCHAR(100),
specialite VARCHAR(100),
telephone VARCHAR(20),
email VARCHAR(100)
);

-- Insertion de l'administrateur par défaut
-- Login: admin / MDP: admin123
INSERT INTO utilisateurs (nom, login, password, role)
VALUES ('Administrateur', 'admin', '$2a$10$8.UnVuG9HHgffUDAlk8q6Ou5HEMFV.EAg74fF.jX.DykzWv2F99mS', 'ADMIN');