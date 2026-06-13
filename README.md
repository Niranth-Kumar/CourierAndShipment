# Courier & Shipment Management System

## Overview

The Courier & Shipment Management System is a Spring Boot-based RESTful web application designed to manage courier operations efficiently. The system provides functionalities for customer management, shipment tracking, package handling, warehouse management, delivery agent management, and payment processing.

This project demonstrates backend development skills using Java, Spring Boot, Spring Data JPA, Hibernate, and MySQL.

---

## Features

### Customer Management

* Add, update, retrieve, and delete customers
* Maintain customer information and shipment history

### Shipment Management

* Create and manage shipments
* Track shipment status throughout the delivery lifecycle
* Associate shipments with customers and packages

### Package Management

* Manage package details
* Support different package types
* Store package information securely

### Delivery Agent Management

* Register and manage delivery agents
* Assign shipments to delivery personnel

### Warehouse Management

* Manage warehouse records
* Track shipment movement through warehouses

### Payment Management

* Record and manage payments
* Support multiple payment methods
* Maintain payment status records

### Tracking History

* Track shipment progress
* Maintain shipment tracking logs

---

## Technology Stack

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* REST APIs

---

## Project Structure

```text
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── exception
 ├── enums
 └── resources
```

### Architecture

The project follows a layered architecture:

* Controller Layer
* Service Layer
* Repository Layer
* Database Layer

---

## API Modules

* Customer API
* Shipment API
* Package API
* Payment API
* Warehouse API
* Delivery Agent API
* Tracking History API

---

## Database

Configure MySQL database credentials in:

```properties
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/courierdb
spring.datasource.username=root
spring.datasource.password=your_password
```

---

## Running the Project

### Clone Repository

```bash
git clone https://github.com/Niranth-Kumar/CourierAndShipment.git
```

### Navigate to Project

```bash
cd CourierAndShipment
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

---

## Learning Outcomes

* REST API Development using Spring Boot
* Layered Architecture Implementation
* JPA Entity Relationships
* Exception Handling
* Database Integration with MySQL
* Backend System Design

---

## Author

**Niranth Kumar**

GitHub: https://github.com/Niranth-Kumar
