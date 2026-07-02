# Stock Manager

## Overview

**Stock Manager** is a RESTful API developed with **Spring Boot** that helps manage product inventory. It allows users to create, retrieve, update, and manage products and categories while maintaining a clear relationship between them.

The project follows a layered architecture (Controller, Service, Repository, Entity) and uses **Spring Data JPA** for database interactions.

---

## Features

* Create new products
* Retrieve all products
* Search products by name
* Manage product categories
* Associate multiple products with a single category
* Automatically generate product creation date
* Automatic primary key generation
* MySQL database integration

---

## Technologies

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* MySQL
* Hibernate
* Lombok
* Maven

---

## Project Structure

```
src
├── controller
├── entity
├── repository
├── service
└── resources
```

---

## Database

The application uses **MySQL**.

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/stock_manager_db
spring.datasource.username=root
spring.datasource.password=
```

---

## API Endpoints

### Create a Product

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

### Get Product By Name

**GET**

```
/api/products/{name}
```

---

## Entity Relationship

```
Category (1)
      │
      │
      │
      ▼
Products (N)
```

A category can contain multiple products, while each product belongs to only one category.

---

## Future Improvements

* Update products
* Delete products (soft delete)
* Product search by reference
* Pagination and sorting
* Authentication and authorization with Spring Security
* Swagger/OpenAPI documentation
* Global exception handling
* Request validation

---

## Author

**Christ Amien**

Java Backend Developer | Spring Boot Enthusiast
