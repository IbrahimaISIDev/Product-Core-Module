# Product Core Module

Ce module contient la logique métier, les entités et la couche de persistance pour la gestion des produits.

## Fonctionnalités
- Entité `Product` (id, name, description, price, quantity)
- `ProductService` avec les méthodes :
    - `createProduct()`
    - `listProducts()`
    - `updateQuantity()`
    - `countLowStockProducts()`

## Versioning
- 0.0.1-SNAPSHOT : createProduct()
- 0.1.0-SNAPSHOT : listProducts()
- 0.2.0-SNAPSHOT : updateQuantity()
- 0.3.0-SNAPSHOT : countLowStockProducts()
- 0.3.0 : Version RELEASE finale
