-- ==========================================================
-- SCRIPT DE PEUPLEMENT FINAL - PROJET NEDUX
-- Mot de passe : password123 | Statuts absences : C# Sync
-- ==========================================================

SET FOREIGN_KEY_CHECKS = 0;

-- 1. VIDAGE DES TABLES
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

-- 2. STRUCTURE DE BASE
INSERT INTO nedux.annees (id_annee, libelle_annee, est_active) VALUES (1, '2025-2026', 1);
INSERT INTO nedux.etablissement (id_etablissement, code_etablissement, nom_etablissement, ville) VALUES (1, 'PRS-75', 'Paris Rives de Seine', 'Paris');

INSERT INTO nedux.salle (numero_salle, type_salle, capacite) VALUES
                                                                 ('B-101', 'TP Informatique', 24), ('B-102', 'TP Informatique', 24), ('B-201', 'Salle de cours', 35),
                                                                 ('A-001', 'Amphi A', 150), ('C-105', 'Labo Réseau', 20), ('D-001', 'Conférence', 50);

INSERT INTO nedux.classes (id_classe, nom_classe, niveau, id_etablissement, id_annee) VALUES
                                                                                          (1, 'BTS SIO 1', 'Bac+1', 1, 1), (2, 'BTS SIO 2', 'Bac+2', 1, 1), (3, 'BUT INFO 1', 'Bac+1', 1, 1), (4, 'MASTER', 'Bac+5', 1, 1);

INSERT INTO nedux.ressources (id_ressources, titre, id_etablissement) VALUES
                                                                                       (1, 'Maths', 1), (2, 'Algo', 1), (3, 'Réseaux', 1), (4, 'SQL', 1), (5, 'Web', 1);

-- 3. INSERTIONS DES COMPTES "TESTS" (IDs 1 à 6 bloqués manuellement)
INSERT INTO nedux.utilisateur (id_utilisateur, nom, prenom, mail, nom_utilisateur, mot_de_passe, id_etablissement, type_utilisateur) VALUES
                                                                                                                                         (1, 'Tagari', 'Abdullah', 'abdullah@nedux.fr', 'abdullah', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ADMIN'),
                                                                                                                                         (2, 'Arif', 'Imran', 'imran@nedux.fr', 'imran', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ADMIN'),
                                                                                                                                         (3, 'Outrebon', 'Seraphin', 'seraphin@nedux.fr', 'seraphin', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ADMIN'),
                                                                                                                                         (4, 'Jacques', 'Enzo', 'enzo@nedux.fr', 'enzo', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ADMIN'),
                                                                                                                                         (5, 'Prof', 'Generique', 'prof@nedux.fr', 'prof', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'PROF'),
                                                                                                                                         (6, 'Etu', 'Generique', 'etu@nedux.fr', 'etu', '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ETUDIANT');

INSERT INTO nedux.admin (id_utilisateur, poste) VALUES (1, 'Directeur'), (3, 'Admin SI'), (4, 'Lead Dev');
INSERT INTO nedux.enseignants (id_utilisateur, specialite) VALUES (5, 'Tronc Commun');
INSERT INTO nedux.etudiants (id_utilisateur, numero_etudiant, id_classe) VALUES (6, '2026-GEN', 1), (2, '2026-GEN-2', 1);

-- 4. GÉNÉRATION AUTOMATIQUE (Professeurs & Étudiants - IDs > 6)
-- 50 Professeurs
INSERT INTO nedux.utilisateur (nom, prenom, mail, nom_utilisateur, mot_de_passe, id_etablissement, type_utilisateur)
SELECT CONCAT('PROF_', id), CONCAT('Nom_', id), CONCAT('p', id, '@nedux.fr'), CONCAT('prof', id), '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'PROF'
FROM (SELECT @row := @row + 1 AS id FROM (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) t1, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5 UNION SELECT 6 UNION SELECT 7 UNION SELECT 8 UNION SELECT 9 UNION SELECT 10) t2, (SELECT @row := 10) r) result;

INSERT INTO nedux.enseignants (id_utilisateur, specialite)
SELECT id_utilisateur, 'Informatique' FROM nedux.utilisateur WHERE type_utilisateur = 'PROF' AND id_utilisateur > 5;

-- 200 Étudiants
INSERT INTO nedux.utilisateur (nom, prenom, mail, nom_utilisateur, mot_de_passe, id_etablissement, type_utilisateur)
SELECT CONCAT('ETU_', id), CONCAT('Nom_', id), CONCAT('e', id, '@nedux.fr'), CONCAT('etu', id), '$2a$12$wk8RLi/oOMiX2CBndrnySOe0WFhy0UY0LUQ4URMVcvqceIpyy74HS', 1, 'ETUDIANT'
FROM (SELECT @row2 := @row2 + 1 AS id FROM (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4) t1, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) t2, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5 UNION SELECT 6 UNION SELECT 7 UNION SELECT 8 UNION SELECT 9 UNION SELECT 10) t3, (SELECT @row2 := 100) r) result;

INSERT INTO nedux.etudiants (id_utilisateur, numero_etudiant, id_classe)
SELECT id_utilisateur, CONCAT('STU-', id_utilisateur), (id_utilisateur % 4) + 1 FROM nedux.utilisateur WHERE type_utilisateur = 'ETUDIANT' AND id_utilisateur > 6;

-- 5. COURS (800 créneaux - Emploi du temps complet sur 2 mois)
INSERT INTO nedux.cours (jour_semaine, heure_debut, heure_fin, id_salle, id_ressources, id_prof, id_classe)
SELECT
    DATE_ADD('2026-03-01', INTERVAL (FLOOR(RAND() * 60)) DAY),
    CONCAT(LPAD(FLOOR(8 + (RAND() * 8)), 2, '0'), ':00:00'),
    CONCAT(LPAD(FLOOR(10 + (RAND() * 8)), 2, '0'), ':00:00'),
    (FLOOR(1 + (RAND() * 5))), (FLOOR(1 + (RAND() * 5))), 5, (FLOOR(1 + (RAND() * 4)))
FROM (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) t1, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) t2, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) t3, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 8) t4;

-- 6. CLUBS ET ASSOCIATIONS (15 clubs)
INSERT INTO nedux.club_asso (nom_club, description, responsable, image_path, est_public, id_etablissement, approval_status) VALUES
                                                                                                               ('BDE Nedux', 'Bureau des étudiants pour l''organisation d''événements.', 'Abdullah Tagari', 'imgClubs/bde.png', 1, 1, 'APPROVED'),
                                                                                                               ('Nedux Gaming', 'Club E-Sport et jeux de société.', 'Imran Arif', 'imgClubs/gaming.png', 1, 1, 'APPROVED'),
                                                                                                               ('Cyber Security Club', 'Ateliers de hacking éthique et CTF.', 'Enzo Jacques', 'imgClubs/cyber.png', 1, 1, 'APPROVED'),
                                                                                                               ('Eco Nedux', 'Association pour le développement durable.', 'Sophie Martin', 'imgClubs/eco.png', 1, 1, 'APPROVED'),
                                                                                                               ('Nedux Sport', 'Club omnisport (Foot, Basket, Running).', 'Seraphin Outrebon', 'imgClubs/sport.png', 1, 1, 'APPROVED'),
                                                                                                               ('Robotique Club', 'Conception et programmation de robots.', 'Jean Dupond', 'imgClubs/robot.png', 1, 1, 'APPROVED'),
                                                                                                               ('Photo & Vidéo', 'Couverture média des événements.', 'Thomas Durand', 'imgClubs/photo.png', 0, 1, 'APPROVED'),
                                                                                                               ('Club Échecs', 'Tournois hebdomadaires.', 'Lucas Bernard', 'imgClubs/chess.png', 1, 1, 'APPROVED'),
                                                                                                               ('Journal de l''École', 'Rédaction de la gazette mensuelle.', 'Admin Nedux', 'imgClubs/news.png', 1, 1, 'APPROVED'),
                                                                                                               ('Musique Nedux', 'Répétitions et concerts.', 'Enzo Jacques', 'imgClubs/music.png', 0, 1, 'APPROVED'),
                                                                                                               ('Club Cuisine', 'Ateliers gastronomiques.', 'Mme Cuisine', 'imgClubs/cook.png', 1, 1, 'APPROVED'),
                                                                                                               ('Nedux Dev', 'Hackathons et projets open-source.', 'Abdullah Tagari', 'imgClubs/dev.png', 1, 1, 'APPROVED'),
                                                                                                               ('Astro Nedux', 'Observation du ciel et sorties.', 'Imran Arif', 'imgClubs/astro.png', 1, 1, 'APPROVED'),
                                                                                                               ('Jeu de Rôle', 'Sessions hebdomadaires.', 'MJ Nedux', 'imgClubs/rpg.png', 1, 1, 'PENDING'),
                                                                                                               ('BDS', 'Bureau des sports.', 'Coach Sport', 'imgClubs/bds.png', 1, 1, 'PENDING');

-- Inscriptions automatiques (Chaque club reçoit 20 membres aléatoires)
INSERT INTO nedux.compose (id_club, id_etudiant, role, date_adhesion, statut)
SELECT
    c.id_club,
    e.id_utilisateur,
    'Membre',
    '2025-09-01',
    'VALIDE'
FROM nedux.club_asso c
         CROSS JOIN (SELECT id_utilisateur FROM nedux.etudiants ORDER BY RAND() LIMIT 300) e
WHERE RAND() < 0.1 -- Distribution semi-aléatoire
    LIMIT 200;

-- 7. ANNONCES (50 messages - Fil d'actualité)
INSERT INTO nedux.annonces (titre, contenu, date_publication, cible, id_expediteur, id_etablissement)
SELECT
    CONCAT('Annonce Officielle #', id),
    'Ceci est un test de contenu long pour l''application Nedux. Ce message permet de valider le rendu visuel et le défilement dans l''interface WPF.',
    DATE_SUB(NOW(), INTERVAL (id) HOUR),
    'Tout le monde', 1, 1
FROM (SELECT @row3 := @row3 + 1 AS id FROM (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) t1, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5 UNION SELECT 6 UNION SELECT 7 UNION SELECT 8 UNION SELECT 9 UNION SELECT 10) t2, (SELECT @row3 := 0) r) result;

-- 8. ASSIDUITÉ (1500 lignes - Statuts synchronisés C#)
INSERT INTO nedux.assiduite (date_debut, date_fin, statut, motif, id_etudiant, id_cours)
SELECT
    NOW(),
    NOW(),
    CASE
        WHEN RAND() < 0.6 THEN 'Justifiée'
        WHEN RAND() < 0.8 THEN 'En attente'
        ELSE 'Non justifiée'
        END,
    'Contrôle automatique de présence',
    (SELECT id_utilisateur FROM nedux.etudiants ORDER BY RAND() LIMIT 1),
    (SELECT id_cours FROM nedux.cours ORDER BY RAND() LIMIT 1)
FROM (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) t1, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) t2, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) t3, (SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 30) t4;

SET FOREIGN_KEY_CHECKS = 1;