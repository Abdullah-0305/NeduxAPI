-- ==========================================================
-- SCRIPT DE PEUPLEMENT COMPLET - PROJET NEDUX
-- Mot de passe pour tous les comptes : password123
-- ==========================================================

SET FOREIGN_KEY_CHECKS = 0;

-- 1. VIDAGE DES TABLES (Ordre hiérarchique)
TRUNCATE TABLE nedux.s_occupe;
TRUNCATE TABLE nedux.compose;
TRUNCATE TABLE nedux.club_asso;
TRUNCATE TABLE nedux.annonces;
TRUNCATE TABLE nedux.assiduite;
TRUNCATE TABLE nedux.evaluations;
TRUNCATE TABLE nedux.notes;
TRUNCATE TABLE nedux.cours;
TRUNCATE TABLE nedux.ressources;
TRUNCATE TABLE nedux.salle;
TRUNCATE TABLE nedux.etudiants;
TRUNCATE TABLE nedux.enseignants;
TRUNCATE TABLE nedux.admin;
TRUNCATE TABLE nedux.utilisateur;
TRUNCATE TABLE nedux.classes;
TRUNCATE TABLE nedux.annees;
TRUNCATE TABLE nedux.etablissement;
TRUNCATE TABLE nedux.justificatif;

-- 2. STRUCTURE DE BASE (Indispensable pour les clés étrangères)
INSERT INTO nedux.annees (id_annee, libelle_annee, est_active) VALUES
(1, '2024-2025', 0), 
(2, '2025-2026', 1),
(3, '2026-2027', 0);

INSERT INTO nedux.etablissement (id_etablissement, code_etablissement, nom_etablissement, adresse, ville, telephone) VALUES
(1, 'PRS-75', 'Paris Rives de Seine', '12 Rue des Écoles', 'Paris', '0140203040'),
(2, 'LYO-69', 'Collège Bellecour', '5 Place Bellecour', 'Lyon', '0472102030'),
(9, 'REN-35', 'Campus Cyber-Sécurité', '5 Rue de la Soif', 'Rennes', '0299102030');

INSERT INTO nedux.salle (id_salle, numero_salle, type_salle, capacite) VALUES
(101, 'Salle 101', 'TP Informatique', 25),
(201, 'Amphi A', 'Amphithéâtre', 150),
(401, 'Labo Réseau', 'TP Réseau', 20);

INSERT INTO nedux.ressources (id_ressources, titre, description, coefficient, id_etablissement) VALUES
(1, 'Programmation Java Avancée', 'Étude de Spring Boot et JPA', 4.0, 1),
(2, 'Administration Réseaux', 'Configuration Switchs CISCO', 3.0, 1),
(3, 'Management de Projet', 'Méthodes Agiles SCRUM', 3.0, 2);

INSERT INTO nedux.classes (id_classe, nom_classe, niveau, id_etablissement, id_annee) VALUES
(1, 'BTS SIO 1ère année', 'Bac+1', 1, 2),
(2, 'Bachelor Cyber-Sécurité', 'Bac+3', 1, 2),
(3, 'Master 1 MIAGE', 'Bac+4', 2, 2);

-- 3. UTILISATEURS (Avec mot de passe haché BCrypt : password123)
-- Hash : $2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS
INSERT INTO nedux.utilisateur (id_utilisateur, nom, prenom, mail, nom_utilisateur, mot_de_passe, id_etablissement, type_utilisateur) VALUES
(1, 'Tagari', 'Abdullah', 'abdullah@nedux.fr', 'abdullah@nedux.fr', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ADMIN'),
(2, 'Arif', 'Imran', 'imran@nedux.fr', 'imran@nedux.fr', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ADMIN'),
(3, 'Outrebon', 'Seraphin', 'seraphin@nedux.fr', 'seraphin@nedux.fr', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ADMIN'),
(4, 'Jacques', 'Enzo', 'enzo@nedux.fr', 'enzo@nedux.fr', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ADMIN'),
(5, 'Dupond', 'Jean', 'j.dupond@paris.fr', 'j.dupond@paris.fr', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'Prof'),
(6, 'Bernard', 'Lucas', 'l.bernard@student.fr', 'l.bernard@student.fr', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'Etudiant'),
(7, 'Durand', 'Thomas', 't.durand@student.fr', 't.durand@student.fr', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 2, 'Etudiant'),
(8, 'Martin', 'Sophie', 's.martin@nedux.fr', 's.martin@nedux.fr', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 2, 'ADMIN');
(9, 'Prof', 'Prof', 'prof@nedux.fr', 'prof@nedux.fr', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'PROF');

-- 4. TABLES FILLES (Héritage JOINED)
INSERT INTO nedux.admin (id_utilisateur, poste) VALUES (1, 'Super Administrateur'), (5, 'Secrétaire');
INSERT INTO nedux.enseignants (id_utilisateur, specialite) VALUES (2, 'Développement & Réseaux');
INSERT INTO nedux.etudiants (id_utilisateur, numero_etudiant, id_classe) VALUES (3, 'ETU2025-001', 1), (4, 'ETU2025-002', 3);

-- 5. COURS ET EMPLOI DU TEMPS
INSERT INTO nedux.cours (id_cours, jour_semaine, heure_debut, heure_fin, id_salle, id_ressources, id_prof, id_classe) VALUES
(1, '2026-02-23', '08:30:00', '10:30:00', 101, 1, 2, 1),
(2, '2026-02-23', '10:45:00', '12:45:00', 401, 2, 2, 1),
(3, '2026-02-24', '14:00:00', '17:00:00', 201, 3, 2, 3),
(4, '2026-02-15', '08:30:00', '10:30:00', 101, 1, 2, 1);

-- 6. NOTES ET ÉVALUATIONS
INSERT INTO nedux.notes (id_note, type_evaluation, nom_devoir, note_max, appreciation, date_saisie, coefficient) VALUES
(1, 'DS', 'Examen Java - Héritage', 20.0, 'Bon niveau général', '2026-01-10', 2.0);

INSERT INTO nedux.evaluations (note, coefficient, date_evaluation, semestre, id_ressources, id_etudiant) VALUES
(14.5, 2.0, '2026-01-15', 1, 1, 3),
(12.0, 1.0, '2026-01-20', 1, 2, 3);

-- 7. VIE SCOLAIRE ET ASSIDUITÉ
INSERT INTO nedux.justificatif (id_justificatif, description, statut, date_depot, date_validation, url_document, id_admin, id_etudiant) VALUES
(1, 'Certificat médical Grippe', 'VALIDE', '2026-02-18', '2026-02-19', 'http://storage.nedux.fr/doc1.pdf', 1, 3);

INSERT INTO nedux.assiduite (date_absence, heure_cours, status, justifie, motif, id_etudiant, id_cours, id_justificatif) VALUES
('2026-02-15', '08:30:00', 'ABSENT', 0, 'Pas de motif', 3, 4, NULL),
('2026-02-18', '14:00:00', 'ABSENT', 1, 'Maladie', 3, 3, 1);

-- 8. CLUBS ET AUDIT
INSERT INTO nedux.club_asso (id_club, nom_club, description, theme, date_creation, actif, id_admin, id_etablissement) VALUES
(1, 'Nedux E-Sport', 'Club Gaming', 'Gaming', '2025-09-10', 1, 1, 1);

INSERT INTO nedux.compose (id_club, id_etudiant, role, date_adhesion, statut) VALUES
(1, 3, 'Président', '2025-09-15', 'VALIDE');

INSERT INTO nedux.annonces (titre, contenu, date_publication, date_expiration, priorite, cible, id_admin, id_etablissement) VALUES
('Bienvenue', 'Ouverture du portail NEDUX', NOW(), '2026-12-31 23:59:59', 'Normale', 'TOUS', 1, 1);

INSERT INTO nedux.s_occupe (id_admin, id_etablissement, type_action, date_action, description) VALUES
(1, 1, 'INITIALISATION', NOW(), 'Importation massive des données de test');

SET FOREIGN_KEY_CHECKS = 1;