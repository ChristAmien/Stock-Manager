# Stock Manager

## Overview

**Stock Manager** is a RESTful API built with **Spring Boot** for managing products and categories in an inventory system.

The project allows you to create, retrieve, and organize products while maintaining a relationship between products and categories.

It is fully containerized using **Docker** and **Docker Compose** for easy deployment.

---

## Features

* Create products
* Retrieve all products
* Search product by name
* Manage categories
* Product → Category relationship (Many-to-One)
* Auto-generated creation date
* MySQL database integration
* Dockerized application
* Docker Compose orchestration

---

## Technologies

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* MySQL 8
* Hibernate
* Lombok
* Maven
* Docker
* Docker Compose

---

## Project Structure

```text
src
├── controllers
├── entities
├── repositories
├── services
└── resources
```

---

## Database Configuration

### Local (application.properties)

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/stock_manager_db
spring.datasource.username=root
spring.datasource.password=
```

---

### Docker Environment

When running with Docker Compose:

```properties
spring.datasource.url=jdbc:mysql://mysql-db:3306/stock_manager_db
spring.datasource.username=root
spring.datasource.password=root
```

---

## API Endpoints

### Create Product

**POST**

```
/api/products
```

Example request:

```json
{
  "name": "HP Laptop",
  "purchasePrice": 250000,
  "sellingPrice": 300000,
  "quantity": 5,
  "minimumStock": 1,
  "active": true,
  "category": {
    "id": 1
  }
}
```

---

### Get All Products

**GET**

```
/api/products
```

---

### Get Product by Name

**GET**

```
/api/products/{name}
```

---

## Entity Relationship

```
Category (1) ──────── (N) Products
```

A category can contain multiple products, but each product belongs to one category.

---

## Docker Setup

### 1. Build the application

```bash
mvn clean package
```

---

### 2. Build Docker image

```bash
docker build -t christamien/stock-manager:v1.0.0 .
```

---

### 3. Run with Docker Compose

```bash
docker compose up -d
```

---

## Docker Compose Configuration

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

## Future Improvements

* Update/Delete products
* DTO layer
* Validation (`@Valid`)
* Global exception handling
* Swagger documentation
* Authentication (JWT)
* Pagination & filtering

---

## Author

**Christ Amien**
Java Backend Developer | Spring Boot | Docker Enthusiast
