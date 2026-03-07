# API-REST-SPRING-BOOT
# 🛒 Product Management REST API

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![REST API](https://img.shields.io/badge/API-RESTful-lightgrey)

A **RESTful API built with Spring Boot** that allows managing store products.  
The application provides endpoints to **create, read, update and delete products (CRUD)** using a **PostgreSQL database**.

This project follows a **layered architecture** commonly used in backend development.

---

# 📚 Table of Contents

- Overview  
- Technologies  
- Project Architecture  
- Database Model  
- API Endpoints  
- Example Requests  
- Running the Project  
- Testing the API  
- Author  

---

# 📖 Overview

The purpose of this project is to develop a **Spring Boot REST API connected to PostgreSQL** that manages products in a store.

The API supports:

- Creating products
- Listing products
- Retrieving a product by ID
- Updating product information
- Deleting products

This project was developed as part of a **backend development exercise using Spring Boot and JPA**.

---

# ⚙️ Technologies Used

| Technology | Description |
|---|---|
| Java 17 | Programming language |
| Spring Boot | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database access |
| PostgreSQL | Relational database |
| Maven | Dependency management |
| Jakarta Validation | Request validation |
| Postman | API testing |

---

# 🏗 Project Architecture

The project follows a **layered architecture**:

```
Controller → Service → Repository → Database
```

### Layers

**Controller**
- Handles HTTP requests
- Exposes REST endpoints

**Service**
- Contains business logic
- Processes application operations

**Repository**
- Uses Spring Data JPA
- Communicates with the database

**Entity**
- Represents database tables

---

# 📁 Project Structure

```
src
 └─ main
     └─ java
         └─ com.api.api_spring_boot
             ├─ controller
             │    └─ ProductController.java
             │
             ├─ service
             │    └─ ProductService.java
             │
             ├─ repository
             │    └─ ProductRepository.java
             │
             ├─ entity
             │    └─ Product.java
             │
             └─ dto
                  ├─ CreateProductRequest.java
                  ├─ UpdateProductRequest.java
                  └─ ProductResponse.java
```

---

# 🗄 Database Model

### Product Entity

| Field | Type | Description |
|---|---|---|
| id | Long | Unique identifier |
| name | String | Product name |
| description | String | Product description |
| price | Double | Product price |
| stock | Integer | Quantity available |
| createdAt | Instant | Creation timestamp |

---

# 🌐 API Endpoints

Base URL

```
http://localhost:8080/api/products
```

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/products | Create a product |
| GET | /api/products | Get all products |
| GET | /api/products/{id} | Get product by ID |
| PUT | /api/products/{id} | Update a product |
| DELETE | /api/products/{id} | Delete a product |

---

# 📬 Example Requests

## Create Product

### Request

```
POST /api/products
```

```json
{
  "name": "Laptop",
  "description": "Gaming laptop",
  "price": 1500,
  "stock": 10
}
```

### Response

```json
{
  "id": 1,
  "name": "Laptop",
  "description": "Gaming laptop",
  "price": 1500,
  "stock": 10,
  "createdAt": "2026-03-06T18:00:00Z"
}
```

---

## Get All Products

```
GET /api/products
```

Response

```json
[
  {
    "id": 1,
    "name": "Laptop",
    "description": "Gaming laptop",
    "price": 1500,
    "stock": 10,
    "createdAt": "2026-03-06T18:00:00Z"
  }
]
```

---

## Get Product by ID

```
GET /api/products/1
```

---

## Update Product

```
PUT /api/products/1
```

```json
{
  "name": "Laptop Pro",
  "description": "High performance laptop",
  "price": 1800,
  "stock": 5
}
```

---

## Delete Product

```
DELETE /api/products/1
```

Response

```
204 No Content
```

---

# 💻 Example CURL Commands

### Create product

```bash
curl -X POST http://localhost:8080/api/products \
-H "Content-Type: application/json" \
-d '{
"name":"Phone",
"description":"Smartphone",
"price":800,
"stock":20
}'
```

---

### Get all products

```bash
curl http://localhost:8080/api/products
```

---

### Delete product

```bash
curl -X DELETE http://localhost:8080/api/products/1
```

---

# 🚀 Running the Project

### 1 Clone the repository

```bash
https://github.com/sebas0040/API-REST-SPRING-BOOT.git
```

---

### 2 Configure PostgreSQL

Edit `application.properties`

```
spring.datasource.url=jdbc:postgresql://localhost:5432/products_db
spring.datasource.username=postgres
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3 Run the application

```bash
mvn spring-boot:run
```

The API will run at:

```
http://localhost:8080
```

---

# 🧪 Testing the API

You can test the endpoints using:

- Postman
- Insomnia
- curl
- Thunder Client (VS Code)

---

# 👨‍💻 Author

Developed as part of a **Spring Boot REST API academic project**.