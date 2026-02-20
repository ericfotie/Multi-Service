# Kafka-Systeme

## 🔹 Présentation du projet

Ce projet est une **architecture microservices** basée sur **Spring Boot**, mettant en évidence la **communication asynchrone entre deux services** :

- **User** : gestion des utilisateurs
- **Compte** : gestion des commandes

Il inclut également :

- **Eureka Service** : service de **découverte** pour tous les microservices
- **Gateway-Service** : **passerelle API** pour centraliser l’accès aux microservices
- **Config-Service** : centralisation des **configurations des microservices**

La communication entre les services se fait via **Kafka**, permettant une approche **asynchrone** et **découplée**.

---

## 🔹 Architecture globale
  +-----------------+
  |   Config-Service |
  +--------+--------+
           |
           v
 +---------+---------+
 |      Eureka       |
 +---------+---------+
           |
           v+-----------+-----------+
| Gateway |
+-----------+-----------+
| |
v v
+---------------+ +---------------+
| User-Service | | Compte-Service |
+---------------+ +---------------+
- **Config-Service** : fournit les configurations centralisées (DB, ports, etc.)  
- **Eureka** : registre pour découvrir automatiquement tous les services  
- **Gateway** : point d’entrée unique pour toutes les requêtes externes  
- **Kafka** : assure la **communication asynchrone** entre `User` et `Commande`  

---

## 🔹 Fonctionnalités principales

### User-Service
- Création, lecture, mise à jour et suppression d’utilisateurs
- Publication des événements utilisateur sur Kafka

### Compte-Service
- Gestion des commandes (CRUD)
- Consommation des événements utilisateurs via Kafka

### Config-Service
- Centralisation des fichiers de configuration pour tous les microservices

### Gateway-Service
- Redirection des requêtes vers les microservices appropriés
- Filtrage et sécurité des requêtes

### Eureka-Service
- Découverte automatique des services
- Réduction des configurations manuelles

---

## 🔹 Prérequis

- Java 17+
- Maven
- Docker & Docker Compose
- Kafka & Zookeeper
- Git

---

## 🔹 Installation et lancement

1. Cloner le projet :

```bash
git clone https://github.com/ericfotie/Kafka-Systeme.git
cd Kafka-Systemecd Config-Service
mvn spring-boot:run

cd Eureka-Service
mvn spring-boot:run

cd Gateway-Service
mvn spring-boot:run

cd User-Service
mvn spring-boot:run

cd Compte-Service
mvn spring-boot:run
