# E-Commerce Backend API

A RESTful e-commerce backend application built using **Java, Spring Boot, Spring Data JPA, and PostgreSQL**. This project focuses on product management, image uploads, and order management using DTOs and entity relationships.

## 🚀 Technologies Used

- **Java 25**
- **Spring Boot 4.2.1**
- **Spring Data JPA**
- **Hibernate**
- **PostgreSQL**
- **Maven**
- **Lombok**
- **Postman** – API testing

## ✨ Features

### 1. Product Management
- Add new products.
- Retrieve all products.
- Retrieve a product by ID.
- Update existing products.
- Delete products.
- Search products using keywords.
- Upload and retrieve product images.

### 2. Order Management
- Place customer orders.
- Generate unique order IDs using UUID.
- Associate orders with multiple order items.
- Associate each order item with a product.
- Calculate individual item totals.
- Retrieve all orders with their associated items.
- Use DTOs to structure API requests and responses.

### 3. Entity Relationships

The project uses JPA relationships to manage the database entities.

- **Order → OrderItem:** One-to-Many
- **OrderItem → Order:** Many-to-One
- **OrderItem → Product:** Many-to-One

Cascade operations are used to persist associated order items when saving an order.

## 📌 API Endpoints

### Product APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/product` | Add a product with an image |
| GET | `/products` | Retrieve all products |
| GET | `/product/{id}` | Retrieve product by ID |
| PUT | `/product/{id}` | Update a product |
| DELETE | `/product/{id}` | Delete a product |
| GET | `/products/search?keyword={keyword}` | Search products |
| GET | `/product/{productId}/image` | Retrieve product image |

### Order APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/place/order` | Place a new order |
| GET | `/orders` | Retrieve all orders |

## 📦 Sample API Requests

### Add Product

**POST** `/product`

Body: `form-data`

- `product1` – Product JSON
- `imageFile` – Product image file

Example product JSON:

```json
{
  "name": "Logitech G Pro X Superlight",
  "brand": "Logitech",
  "description": "Lightweight wireless gaming mouse",
  "price": 12999.00,
  "category": "Gaming Accessories",
  "available": "Yes",
  "releaseDate": "2025-01-15",
  "stockQuantity": "25"
}
```

### Place Order

**POST** `/place/order`

Body: `raw JSON`

```json
{
  "customerName": "Ayush",
  "email": "ayush@gmail.com",
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```

Example response:

```json
{
  "orderId": "generated-uuid",
  "customerName": "Ayush",
  "email": "ayush@gmail.com",
  "status": "PENDING",
  "orderDate": "2026-12-26",
  "items": [
    {
      "productName": "Logitech G Pro X Superlight",
      "quantity": 2,
      "totalPrice": 25998.00
    }
  ]
}
```

## 🗄️ Database Configuration

This project uses PostgreSQL.

Create a database named `ayush` and configure your database credentials in `application.properties`.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ayush
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Replace the username and password with your PostgreSQL credentials.

## ⚙️ Running the Project

1. Clone the repository:

```bash
git clone YOUR_REPOSITORY_URL
```

2. Open the project in IntelliJ IDEA or your preferred Java IDE.

3. Configure your PostgreSQL database credentials.

4. Make sure PostgreSQL is running.

5. Run the Spring Boot application.

6. Use Postman to test the REST APIs.

The application runs at:

```text
http://localhost:8080
```

## 📚 What I Learned

Through this project, I gained practical experience with:

- Building RESTful APIs using Spring Boot.
- Implementing CRUD operations.
- Working with Spring Data JPA and Hibernate.
- Mapping entity relationships using `@OneToMany` and `@ManyToOne`.
- Understanding DTOs and separating API data transfer objects from database entities.
- Handling multipart requests and file uploads.
- Managing database transactions using `@Transactional`.
- Testing APIs using Postman.
- Working with PostgreSQL.

## 🔮 Future Improvements

- Build a frontend using React.
- Implement user authentication and authorization.
- Add shopping cart functionality.
- Introduce payment integration.
- Improve exception handling and input validation.

---

**Author:** Ayush Pun  
**Project:** E-Commerce Backend API