# Product Core Module

## Description

Ce module `product-core` contient la logique métier principale de l'application de gestion de produits. Il s'agit d'une bibliothèque réutilisable qui fournit les entités, repositories et services pour la gestion des produits.

## Architecture

### Entités
- **Product** : Entité JPA représentant un produit avec ses attributs (id, nom, description, prix, quantité)

### Repositories  
- **ProductRepository** : Interface Spring Data JPA pour l'accès aux données des produits

### Services
- **ProductService** : Service métier avec les opérations suivantes :
  - `createProduct(Product)` : Créer un nouveau produit
  - `listProducts()` : Lister tous les produits
  - `updateQuantity(Long, int)` : Mettre à jour la quantité d'un produit
  - `countLowStockProducts()` : Compter les produits avec stock faible (quantité <= 5)

## Technologies

- **Java 17**
- **Spring Boot 3.2.4**
- **Spring Data JPA**
- **MySQL Connector**
- **Lombok**
- **Maven**

## Compilation

```bash
mvn clean compile
```

## Installation Locale

```bash
mvn clean install -DskipTests
```

## Déploiement sur Nexus

```bash
mvn clean deploy -DskipTests
```

## Version

- **Version actuelle** : 0.3.1-SNAPSHOT
- **Groupe** : sn.isi.l3gl.core
- **Artefact** : product-core

## Utilisation

Ce module est conçu pour être utilisé comme dépendance dans d'autres applications :

```xml
<dependency>
    <groupId>sn.isi.l3gl.core</groupId>
    <artifactId>product-core</artifactId>
    <version>0.3.1-SNAPSHOT</version>
</dependency>
```

## Configuration

La configuration de la base de données doit être fournie par l'application qui utilise ce module via `application.properties`.

## Tests

```bash
mvn test
```

## Auteur

Projet académique - Gestion de Produits