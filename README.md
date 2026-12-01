# Product Management System

A RESTful backend service built with **Spring Boot**, **Spring Data JPA**, and **MySQL** for managing products and warehouse inventory.

---

## 🚀 Features

- **Add Product**: Save new product records with name, price, and quantity.
- **Get All Products**: Retrieve all products currently stored in the database.
- **Get Product By ID**: Fetch product details by its unique identifier.
- **Update Product**: Update product name, price, and quantity by ID with `200 OK` or `404 Not Found`.
- **Delete Product**: Remove product by ID with `204 No Content` or `404 Not Found`.
- **Search, Pagination & Sorting**: Case-insensitive product search by name with configurable `page`, `size`, `sortBy`, and `direction` using Spring Data JPA `Page` and `Pageable`.
- **Input Validation**: Field-level validation constraints (`@NotBlank`, `@Positive`, `@Min`) on product properties.
- **Centralized Exception Handling**: Global exception handling via `@RestControllerAdvice` returning clean `404 Not Found` responses.
- **Database Persistence**: Automatic schema management and relational persistence using JPA/Hibernate with MySQL.

---

## 🛠️ Tech Stack

- **Java**: 17
- **Framework**: Spring Boot (Spring Web, Spring Data JPA, Spring Validation)
- **Database**: MySQL
- **Build Tool**: Maven

---

## 📂 Project Structure

```
productManagement/
├── src/
│   ├── main/
│   │   ├── java/com/jai/productManagement/
│   │   │   ├── Controller/      # REST API Controllers (productController.java, GlobalExceptionHandler.java)
│   │   │   ├── Entity/          # JPA Entities & response models (productEntity.java, ProductPageResponse.java)
│   │   │   ├── Repository/      # Spring Data JPA Repositories (productRepository.java)
│   │   │   ├── Service/         # Business logic layer (productService.java)
│   │   │   └── ProductManagementApplication.java # Spring Boot Main Class
│   │   └── resources/
│   │       └── application.properties # App & Database configurations
│   └── test/
├── pom.xml
└── README.md
```

---

## ⚙️ Configuration & Setup

### 1. Prerequisites
- **JDK 17** or later installed
- **MySQL Server** installed and running
- **Maven** (or use the included `./mvnw` wrapper)

### 2. Database Configuration
Create a database in MySQL:
```sql
CREATE DATABASE spring_tast;
```

Update your database credentials in `src/main/resources/application.properties` if needed:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/spring_tast?useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Build & Run
Run the application using Maven:
```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

The server will start at `http://localhost:8080`.

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/` | Health check endpoint |
| `POST` | `/api/products` | Add a new product |
| `GET` | `/api/products` | Retrieve all products |
| `GET` | `/api/products/{ID}` | Retrieve a product by ID |
| `PUT` | `/api/products/{ID}` | Update a product by ID (200 OK / 404 Not Found) |
| `DELETE` | `/api/products/{ID}` | Delete a product by ID (204 No Content / 404 Not Found) |
| `GET` | `/api/products/search` | Search products by name with pagination and sorting |

---

### Request & Response Examples

#### 1. Add Product (`POST /api/products`)
**Request Body:**
```json
{
  "name": "Wireless Mouse",
  "price": 24.99,
  "quantity": 50
}
```

**Response (`200 OK`):**
```json
{
  "id": 1,
  "name": "Wireless Mouse",
  "price": 24.99,
  "quantity": 50
}
```

#### 2. Get All Products (`GET /api/products`)
**Response (`200 OK`):**
```json
[
  {
    "id": 1,
    "name": "Wireless Mouse",
    "price": 24.99,
    "quantity": 50
  }
]
```

#### 3. Get Product By ID (`GET /api/products/1`)
**Response (`200 OK`):**
```json
{
  "id": 1,
  "name": "Wireless Mouse",
  "price": 24.99,
  "quantity": 50
}
```

#### 4. Update Product (`PUT /api/products/1`)
**Request Body:**
```json
{
  "name": "Wireless Mouse Pro",
  "price": 29.99,
  "quantity": 80
}
```

**Response (`200 OK`):**
```json
{
  "id": 1,
  "name": "Wireless Mouse Pro",
  "price": 29.99,
  "quantity": 80
}
```
*(Returns `404 Not Found` if the product ID does not exist)*

#### 5. Delete Product (`DELETE /api/products/1`)
**Response (`204 No Content`):**
*(Empty body on successful deletion. Returns `404 Not Found` if the product ID does not exist)*

#### 6. Search Products with Pagination & Sorting (`GET /api/products/search`)
**Query Parameters:**
| Parameter | Default | Description |
|---|---|---|
| `name` | `""` | Case-insensitive partial product name filter |
| `page` | `0` | Zero-based page index (`>= 0`) |
| `size` | `10` | Page size (`1` to `100`) |
| `sortBy` | `id` | Sort field (`id`, `name`, `price`, `quantity`; other values default to `id`) |
| `direction` | `asc` | Sort direction (`asc` or `desc`) |

**Example Requests:**
- `GET /api/products/search?name=laptop`
- `GET /api/products/search?page=0&size=5`
- `GET /api/products/search?sortBy=price&direction=desc`
- `GET /api/products/search?name=laptop&page=0&size=5&sortBy=price&direction=asc`

**Response (`200 OK`):**
```json
{
  "content": [
    {
      "id": 1,
      "name": "Dell Laptop",
      "price": 55000.0,
      "quantity": 10
    }
  ],
  "pageNumber": 0,
  "pageSize": 5,
  "totalElements": 12,
  "totalPages": 3,
  "last": false
}
```

---

## 👤 Author
- **Jayakrishna** ([@jayakrishna9655](https://github.com/jayakrishna9655))
