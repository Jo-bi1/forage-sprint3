# 🌊 Gestion Forage - Application CRUD Simplifiée

Application Spring Boot pour la gestion des clients et demandes de forage avec interface web JSP.

## 📋 Description

Application de gestion pour une entreprise de forage avec :
- **Gestion des clients** (nom, contact)
- **Gestion des demandes** (lieu, district, date)
- **Système de devis** avec détails
- **Suivi des travaux** avec statuts
- **Interface web simple** avec JSP et Bootstrap

## �️ Stack Technique

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **PostgreSQL**
- **JSP + JSTL**
- **Bootstrap 5**
- **Lombok**
- **Maven**

## �️ Schéma de Base de Données

Le schéma simplifié utilise les tables suivantes :

- `Client` - Informations client (nom, contact)
- `Demande` - Demandes de forage (lieu, district, date)
- `Devis` - Devis avec montants
- `Detail_Devis` - Détails des devis
- `Type_Devis` - Types de devis disponibles
- `Statut` - Statuts des travaux
- `Travaux` - Travaux associés aux demandes
- `Demande_Status` - Historique des changements de statut

## 🚀 Installation et Démarrage

### 1. Prérequis
- Java 17+
- Maven 3.6+
- PostgreSQL 12+

### 2. Configuration de la base de données
```sql
-- Créer la base de données
CREATE DATABASE forage;

-- Se connecter à la base
\c forage;

-- Exécuter le schéma
\i new-data.sql;

-- Ajouter les données de test
\i new-test-data.sql
```

### 3. Configuration de l'application
Configurer `src/main/resources/application.properties` :
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/forage
spring.datasource.username=postgres
spring.datasource.password=1234
```

### 4. Compiler et lancer l'application
```bash
mvn clean install
mvn spring-boot:run
```

## 🌐 Interface Web

L'application est accessible sur `http://localhost:8080/web`

### Pages disponibles
- **Accueil** : `http://localhost:8080/web` - Tableau de bord avec statistiques
- **Clients** : `http://localhost:8080/web/clients` - Gestion des clients
- **Créer Client** : `http://localhost:8080/web/clients/new` - Formulaire de création

## � Fonctionnalités

### ✅ Clients
- **Lister** tous les clients
- **Créer** un nouveau client (nom, contact)
- **Modifier** un client existant
- **Supprimer** un client
- **Rechercher** des clients

### ✅ Demandes
- **Lister** toutes les demandes
- **Créer** une nouvelle demande
- **Modifier** une demande existante
- **Supprimer** une demande
- **Rechercher** des demandes

### ✅ Interface Utilisateur
- **Design responsive** avec Bootstrap 5
- **Messages** de succès et d'erreur
- **Navigation** intuitive
- **Confirmations** pour les suppressions

## 📁 Structure du Projet

    "ville": "Paris",
    "pays": "France"
  }'
```

### Créer une demande
```bash
curl -X POST http://localhost:8080/api/demandes \
  -H "Content-Type: application/json" \
  -d '{
    "client": {"id": 1},
    "status": {"id": 1},
    "dateDemande": "2024-01-15",
    "description": "Demande de forage pour jardin",
    "lieu": "123 Rue de la Forêt, Paris"
  }'
```

## 🏗️ Structure du projet

```
src/main/java/com/forage/
├── controller/          # Contrôleurs REST
├── service/            # Services métiers
├── repository/         # Repositories Spring Data
├── entity/             # Entités JPA
├── dto/                # Data Transfer Objects
├── exception/          # Gestion des exceptions
└── ForageApplication.java # Classe principale
```

## 🔧 Configuration

La configuration principale se trouve dans `application.properties`:

- Connexion à la base de données
- Configuration JPA/Hibernate
- Port du serveur
- Niveau de logging

## 🧪 Tests

Pour lancer les tests:
```bash
mvn test
```

## 📊 Base de données

Le schéma de la base de données est défini dans `Data-Forage-V2.sql` avec les tables principales:
- `client` - Informations des clients
- `demande` - Demandes de forage
- `status` - Statuts des demandes
- `entreprise` - Entreprises intervenantes
- `devis` - Devis associés
- Et bien d'autres...

## 🤝 Contribuer

1. Fork le projet
2. Créer une branche (`git checkout -b feature/AmazingFeature`)
3. Commit les changements (`git commit -m 'Add some AmazingFeature'`)
4. Push vers la branche (`git push origin feature/AmazingFeature`)
5. Ouvrir une Pull Request
