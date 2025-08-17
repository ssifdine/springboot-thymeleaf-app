# SpringMVCThymeleafSecurity

SpringMVCThymeleafSecurity est une application web de gestion de produits et de catégories, développée avec **Spring Boot**, **Spring Security**, **Spring Data JPA**, **Thymeleaf** et **Bootstrap 5**.  
Elle propose une gestion complète des produits et des catégories avec des rôles utilisateurs (USER, ADMIN), un contrôle d'accès sécurisé et une base H2 embarquée prête à l'emploi.

---

## Fonctionnalités principales

- **Authentification & Autorisation** via Spring Security (users en mémoire, rôles USER & ADMIN)
- **Gestion des produits** : CRUD complet (ajout, édition, suppression, recherche par nom)
- **Gestion des catégories** : CRUD complet (ajout, édition, suppression, recherche par nom)
  - Suppression sécurisée : impossible de supprimer une catégorie qui contient encore des produits (message d'erreur affiché à l'utilisateur)
- **Filtrage/recherche** par nom pour produits et catégories
- **Interface utilisateur moderne** grâce à Bootstrap 5 et Thymeleaf
- **Console H2** accessible pour inspection rapide de la base (en dev)

---

## Prérequis

- Java 17+
- Maven 3.8+
- Navigateur web moderne

---

## Installation & Lancement

1. **Cloner le projet**

   ```bash
   git clone https://github.com/[VOTRE_GITHUB]/SpringMVCThymeleafSecurity.git
   cd SpringMVCThymeleafSecurity
   ```

2. **Construire le projet**

   ```bash
   mvn clean install
   ```

3. **Lancer l'application**

   ```bash
   mvn spring-boot:run
   ```

4. **Accéder à l'application**

   - [http://localhost:8080/](http://localhost:8080/)
   - Console H2 : [http://localhost:8080/h2-console](http://localhost:8080/h2-console) (user : `sa`, sans mot de passe)

---

## Comptes utilisateurs par défaut

| Nom d'utilisateur | Mot de passe | Rôles        |
|-------------------|--------------|--------------|
| admin             | 1234         | USER, ADMIN  |
| user1             | 1234         | USER         |
| user2             | 1234         | USER         |

---

## Structure du projet

- **/src/main/java/ma/saifdine/hd/springmvcthymeleafsecurity**
  - `controller/` : Contrôleurs Spring MVC (gestion produits & catégories)
  - `entities/` : Entités JPA (`Product`, `Category`)
  - `repositories/` : Interfaces JPA Repository
  - `security/` : Configuration Spring Security
- **/src/main/resources/templates/** : Vues Thymeleaf (produits, catégories, login, erreurs, etc)
- **/src/main/resources/application.properties** : Configuration (port, H2, JPA...)
- **/pom.xml** : Dépendances Maven

---

## Points techniques et sécurité

- **Spring Security**
  - Authentification via InMemoryUserDetailsManager
  - Autorisation par rôles (méthodes @PreAuthorize et antMatchers)
  - Page de login personnalisée, gestion de déconnexion
  - Page d'erreur d'accès refusé

- **Gestion des entités**
  - Suppression d'une catégorie impossible si elle contient des produits (intégrité référentielle)
  - Validation des champs côté back-end (`@NotEmpty`, `@Size`, `@Min`...)

- **Thymeleaf**
  - Utilisation du dialecte spring-security pour l'affichage conditionnel
  - Layout principal commun à toutes les pages

---

## Personnalisation

- Pour ajouter d'autres rôles, utilisateurs ou fonctionnalités (pagination, upload d'images, etc.), modifiez la config Spring Security et les entités.
- Pour utiliser une vraie base de données (ex : MySQL), changez la configuration dans `application.properties`.

---

## Exemples d'écran

- Page login  
- Liste des produits (recherche, édition, suppression)  
- Liste des catégories (blocage suppression si des produits existent)

---

## Licence

Projet éducatif, libre de réutilisation et d'adaptation.

---

## Auteur

Saifdine H.D.  
