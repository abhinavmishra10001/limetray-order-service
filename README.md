## LimeTray Order Service (Backend Assignment)

## Overview
This is a Spring Boot backend service for processing **food delivery orders**.  
It supports:
- Placing new orders
- Fetching all orders (with pagination + sorting)
- Fetching a single order by ID
- Updating order status manually
- Asynchronous background order processing (via in-memory queue simulating AWS SQS)

Tech Stack:
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MySQL
- In-memory queue (simulating AWS SQS, can be swapped for real SQS)
- Maven

---

## Setup Instructions

1. Prerequisites
- Java 17+
- Maven 3+
- MySQL (local installation or Docker)

2. Clone the repository

git clone https://github.com/abhinavmishra10001/limetray-order-service.git
cd limetray-order-service



3. Database Setup

##Run the SQL migration script to create the DB + table:

CREATE DATABASE IF NOT EXISTS limetray_orders;
USE limetray_orders;

CREATE TABLE IF NOT EXISTS orders (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  customer_name VARCHAR(200) NOT NULL,
  items TEXT NOT NULL,
  total_amount DECIMAL(12,2) NOT NULL,
  order_time DATETIME(6) NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'CREATED',
  INDEX idx_order_time (order_time),
  INDEX idx_status (status)
);



4. Configure application properties

##Copy the example file and set your MySQL username/password:

cp src/main/resources/application.properties.example src/main/resources/application.properties

#Edit application.properties:
spring.datasource.url=jdbc:mysql://localhost:3306/limetray_orders
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8081


5. Build & Run
./mvnw clean package
./mvnw spring-boot:run



##API Endpoints

Base URL: http://localhost:8081/api/orders

1. Place an Order

**POST** /api/orders

***Request(no orderTime, server sets automatically):***

{
  "customerName": "Amit Kumar",
  "items": ["Paneer Butter Masala", "Garlic Naan"],
  "totalAmount": 399.50
}


***Response:***

{
  "id": 1,
  "customerName": "Amit Kumar",
  "items": ["Paneer Butter Masala", "Garlic Naan"],
  "totalAmount": 399.50,
  "orderTime": "2025-09-10T10:45:23Z",
  "status": "CREATED"
}

2. Get All Orders (with pagination)

**GET** /api/orders?page=0&size=5&sortBy=orderTime&direction=desc

***Response:***

{
  "content": [
    {
      "id": 1,
      "customerName": "Amit Kumar",
      "items": ["Paneer Butter Masala", "Garlic Naan"],
      "totalAmount": 399.50,
      "orderTime": "2025-09-10T10:45:23Z",
      "status": "PROCESSED"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "last": true,
  "size": 5,
  "number": 0
}

3. Get Single Order

**GET** /api/orders/{id}

***Response:***

{
  "id": 1,
  "customerName": "Amit Kumar",
  "items": ["Paneer Butter Masala", "Garlic Naan"],
  "totalAmount": 399.50,
  "orderTime": "2025-09-10T10:45:23Z",
  "status": "PROCESSED"
}

4. Update Order Status (manual)

**PATCH** /api/orders/{id}/status

***Request:***

{
  "status": "CANCELLED"
}


***Response:***

{
  "id": 1,
  "customerName": "Amit Kumar",
  "items": ["Paneer Butter Masala", "Garlic Naan"],
  "totalAmount": 399.50,
  "orderTime": "2025-09-10T10:45:23Z",
  "status": "CANCELLED"
}

###Asynchronous Processing (Queue Simulation)

1. When you place an order, its initial status = CREATED.

2. The order ID is pushed into an in-memory queue.

3. A background consumer runs every 5 seconds:
    a. Marks order as PROCESSING
    b. Then immediately marks order as PROCESSED

4. To test:
    a. Place an order (POST /api/orders)
    b. Immediately fetch (GET /api/orders/{id}) → status will be CREATED
    c. Wait ~5 seconds and fetch again → status becomes PROCESSED

###Notes

a. orderTime is set automatically by the server when an order is placed. Clients should not send orderTime in the request.
b. OrderMapper converts between DB entity (items stored as comma-separated string) and DTO (items as List<String>).
c. Exception handling via ApiExceptionHandler gives clean error messages.
d. Indexes on order_time and status optimize queries.

