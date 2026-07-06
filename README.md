# 📦 Stock Manager

## Overview

**Stock Manager** is a RESTful API built with **Spring Boot** for managing products, categories, and suppliers in an inventory system.

The project allows full CRUD operations on inventory data and manages relationships between entities in a structured way.

It is fully containerized using **Docker** and **Docker Compose** for easy deployment.

---

## ✨ Features

### 📦 Products
- Create products
- Retrieve all products
- Search product by name
- Soft delete products
- Auto-generated creation date

### 🗂️ Categories
- Create categories
- Retrieve all categories
- Update categories
- Delete categories

### 🏭 Suppliers
- Create suppliers
- Retrieve all suppliers
- Update suppliers
- Soft delete suppliers (active/inactive)

---

## 🔗 Entity Relationships

### Category → Products

A category can contain multiple products, but each product belongs to one category.

```
Category (1) ──────── (N) Products
```

### Supplier → Products

A supplier can provide multiple products, but each product belongs to one supplier.

```
Supplier (1) ──────── (N) Products
```

---

## 🧱 Technologies

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL 8
- Lombok
- Maven
- Docker
- Docker Compose

---

## 📁 Project Structure

```
src
├── controllers
├── dtos
├── entities
├── repositories
├── services
└── resources
```

The API now relies on a dedicated **DTO layer** to decouple the exposed contract from the JPA entities. Request DTOs (e.g. `ProductRequestDTO`) omit fields like `id` and `createdAt`, which are managed internally, avoiding issues such as sending `"id": null` on creation and keeping the persistence model independent from the API model.

---

## 🗄️ Database Configuration

### Local (`application.properties`)

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/stock_manager_db
spring.datasource.username=root
spring.datasource.password=
```

### Docker Environment

```properties
spring.datasource.url=jdbc:mysql://mysql-db:3306/stock_manager_db
spring.datasource.username=root
spring.datasource.password=root
```

---

## 🚀 API Endpoints

### 📦 Products

**Create Product**
```
POST /api/products
```
```json
{
  "name": "HP Laptop",
  "reference": "HP-001",
  "description": "Business laptop",
  "purchasePrice": 250000,
  "sellingPrice": 300000,
  "quantity": 5,
  "minimumStock": 1,
  "active": true,
  "category": {
    "id": 1
  },
  "supplier": {
    "id": 2
  }
}
```
> Payload validated against `ProductRequestDTO` (no `id` or `createdAt` fields expected).

**Get All Products**
```
GET /api/products
```

**Search Product by Name**
```
GET /api/products/search?name=hp
```

**Delete Product (Soft Delete)**
```
DELETE /api/products/{id}
```

### 🗂️ Categories

**Create Category**
```
POST /api/categories
```

**Get All Categories**
```
GET /api/categories
```

**Update Category**
```
PUT /api/categories/{id}
```

**Delete Category**
```
DELETE /api/categories/{id}
```

### 🏭 Suppliers

**Create Supplier**
```
POST /api/supplier
```

**Get All Suppliers**
```
GET /api/supplier
```

**Update Supplier**
```
PUT /api/supplier/{id}
```

**Delete Supplier (Soft Delete)**
```
DELETE /api/supplier/{id}
```

---

## 🐳 Docker Setup

1. **Build application**
   ```bash
   mvn clean package
   ```

2. **Build Docker image**
   ```bash
   docker build -t christamien/stock-manager:v1.0.0 .
   ```

3. **Run with Docker Compose**
   ```bash
   docker compose up -d
   ```

### Docker Compose Configuration

```yaml
version: "3.8"

services:

  mysql-db:
    image: mysql:8.0
    container_name: stock-mysql
    restart: always
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: stock_manager_db
    ports:
      - "3306:3306"

  stock-manager:
    image: christamien/stock-manager:v1.0.0
    container_name: stock-manager-app
    restart: always
    depends_on:
      - mysql-db
    ports:
      - "8080:8080"
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql-db:3306/stock_manager_db
      SPRING_DATASOURCE_USERNAME: root
      SPRING_DATASOURCE_PASSWORD: root
```

---

## ✅ Recent Improvements

- [x] DTO layer

## 🚀 Future Improvements

- [ ] Global exception handling
- [ ] Validation (`@Valid`)
- [ ] Swagger documentation
- [ ] JWT Authentication
- [ ] Pagination & filtering
- [ ] Stock movement tracking (IN / OUT)
- [ ] Low stock alerts

---

## 👨‍💻 Author

**Christ Amien**
Java Backend Developer | Spring Boot | Docker Enthusiast 🚀