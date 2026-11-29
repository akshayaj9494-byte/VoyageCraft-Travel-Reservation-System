# ✈️ VoyageCraft – Travel Reservation System

### Multi-Destination Travel Package & Reservation Orchestration Platform

VoyageCraft is a microservices-based travel reservation application developed using **Java, Spring Boot and Spring Cloud**. It provides a modular platform for managing travel packages, user authentication, bookings and payments.

The application uses Eureka Service Discovery and Spring Cloud API Gateway to support communication between independent microservices.

---

## 🚀 Project Overview

Traditional travel reservation systems often manage users, packages, bookings and payments in a single application.

VoyageCraft uses a **Microservices Architecture**, where each major functionality operates as an independent service.

### Main Objectives

- Manage travel packages.
- Authenticate users using JWT.
- Create and manage travel bookings.
- Process payment requests.
- Enable communication between microservices.
- Support service discovery and load balancing.

---

## 🏗️ System Architecture

The project consists of six microservices:

| Microservice | Port | Responsibility |
|---|---:|---|
| Eureka Server | 8761 | Service registration and discovery |
| API Gateway | 8080 | Central entry point for API requests |
| Auth Service | 8081 | User authentication and JWT generation |
| Package Service | 8082, 8083 | Travel package management |
| Booking Service | 8084 | Booking management and orchestration |
| Payment Service | 8085 | Payment processing |

### Architecture Flow

Client → API Gateway → Eureka Discovery → Required Microservice

Package Service has two instances running on ports 8082 and 8083 to support load balancing.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.5.6 | Backend development |
| Spring Cloud 2025.0.0 | Microservices integration |
| Spring Cloud Gateway | API routing |
| Netflix Eureka | Service discovery |
| Spring Security / JWT | Authentication |
| Spring Data JPA | Database operations |
| MySQL | Database |
| Maven | Build and dependency management |
| Postman | API testing |
| JUnit 5 | Unit testing |
| Mockito | Mocking dependencies |
| Eclipse IDE | Development environment |
| Git & GitHub | Version control |

---

## 📂 Project Structure

```text
VoyageCraft/
│
├── eureka-server/
│
├── api-gateway/
│
├── authservice/
│
├── package-service/
│   └── src/
│       ├── main/
│       │   └── java/
│       └── test/
│           └── java/
│
├── booking-service/
│
└── payment-service/
```

---

## ⚙️ Main Features

### 1. User Authentication
- User login and authentication.
- JWT token generation.
- Bearer token-based API access.
- Invalid token rejection.

### 2. Travel Package Management
- Create travel packages.
- Retrieve all packages.
- Retrieve packages by ID.
- Update package details.
- Delete packages.
- Reduce package availability.

### 3. Booking Management
- Create travel bookings.
- Retrieve booking details.
- Update bookings.
- Delete bookings.
- Coordinate package and payment services.

### 4. Payment Management
- Process payment requests.
- Handle payment status.
- Integrate payment operations with booking workflow.

### 5. Service Discovery
- Register microservices with Eureka.
- Discover available service instances.
- Monitor registered services.

### 6. Load Balancing
- Two Package Service instances.
- API Gateway integration.
- Eureka-based service discovery and load balancing.

---

## 🔗 API Endpoints

### Package Service

Base URL: `http://localhost:8080/packages`

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | `/packages` | Create package |
| GET | `/packages` | Get all packages |
| GET | `/packages/{id}` | Get package by ID |
| PUT | `/packages/{id}` | Update package |
| DELETE | `/packages/{id}` | Delete package |
| PUT | `/packages/{id}/reduce-availability` | Reduce availability |

### Other Services

| Service | Base Endpoint |
|---|---|
| Authentication | `/auth/**` |
| Booking | `/bookings/**` |
| Payment | `/payments/**` |

---

## 🧪 Testing Implementation

Testing is implemented using JUnit 5, Mockito and Spring Boot Test.

### Unit Testing
- Test package retrieval by ID.
- Test package creation.
- Mock repository dependencies using Mockito.

### Spring Boot Testing
- Verify Spring Boot application context loading.

### Test Execution

Run the following Maven command inside the Package Service project:

```bash
mvn clean test
```

**Recorded test execution:**

- Tests Run: 3
- Failures: 0
- Errors: 0
- Skipped: 0
- Build Status: SUCCESS

---

## ▶️ How to Run the Project

### Prerequisites

- Java 17
- Maven
- MySQL
- Eclipse IDE or another Java IDE
- Postman

### Step 1: Clone Repository

```bash
git clone https://github.com/akshayaj9494-byte/VoyageCraft-Travel-Reservation-System.git
```

### Step 2: Configure Database

Configure the MySQL database connection in the respective microservices' `application.properties` files.

