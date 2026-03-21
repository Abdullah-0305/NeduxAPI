# Nedux API - Système de Gestion Scolaire

Nedux API est le backend d'une solution de gestion académique complète permettant de gérer les utilisateurs (étudiants, professeurs, administrateurs), les cours, les notes et l'assiduité.

---

## 🛠 Technologies Utilisées

* **Framework :** Spring Boot 4.0.1 (Java 21)
* **Base de Données :** MySQL 9.x
* **ORM :** Hibernate 7.2 / Spring Data JPA
* **Outils :** Project Lombok, Maven/Gradle

---

## 📂 Structure du Projet

Le projet suit une architecture standard en couches :

* `com.neduxapi.apinedux.entities` : Modèles de données (MLD traduit en classes Java).
* `com.neduxapi.apinedux.repositories` : Interfaces de communication avec la base de données (Spring Data JPA).
* `com.neduxapi.apinedux.controllers` : Points d'entrée de l'API REST (Endpoints).
* `src/main/resources/application.properties` : Configuration de la base de données.

---

## 🚀 Installation et Lancement Local

### 1. Prérequis
* Avoir installé **Java 21**.
* Avoir un serveur **MySQL** actif (via Homebrew ou installateur officiel).
* Un client SQL comme **TablePlus** ou **MySQL Workbench**.

### 2. Configuration de la Base de Données
Avant de lancer l'application, connectez-vous à MySQL en `root` et exécutez les commandes suivantes pour préparer l'environnement :

```sql
-- Création de la base de données
CREATE DATABASE nedux;

-- Création de l'utilisateur dédié
CREATE USER 'nedux_user'@'localhost' IDENTIFIED BY 'nedux_pass';

-- Attribution des privilèges
GRANT ALL PRIVILEGES ON nedux.* TO 'nedux_user'@'localhost';
FLUSH PRIVILEGES;
```
### 3. Configuration de l'application

Vérifiez que le fichier src/main/resources/application.properties contient les bonnes informations :

```bash
spring.datasource.url=jdbc:mysql://localhost:3306/nedux?allowPublicKeyRetrieval=true&useSSL=false
spring.datasource.username=nedux_user
spring.datasource.password=nedux_pass
spring.jpa.hibernate.ddl-auto=update
```

### 4.Lancement

1. Ouvrez le projet dans IntelliJ IDEA.
2. Attendez que Maven/Gradle télécharge les dépendances.
3. Lancez la classe `ApiNeduxApplication`.
4. À l'issue du premier lancement, les 26 tables seront automatiquement créées dans la base `nedux`.