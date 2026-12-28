# High-Concurrency Ticket Booking System

A backend system designed to handle concurrent ticket reservations using Java 21, Spring Boot, and Microservices Architecture.

The project focuses on reliable seat inventory management, concurrent booking requests, distributed communication, and consistency across services.

## Overview

The goal is to design and build a scalable ticket booking backend where multiple users can attempt to reserve the same seats concurrently without creating duplicate bookings or overselling available inventory.

The system is being developed incrementally, with an emphasis on clean architecture, transaction management, distributed systems concepts, and practical backend engineering.

## Technology Stack

| Category | Technology |
|---|---|
| Language | Java 21 |
| Backend Framework | Spring Boot 4 |
| Microservices | Spring Cloud |
| Service Discovery | Netflix Eureka |
| Configuration Management | Spring Cloud Config |
| Database | PostgreSQL |
| Caching | Redis |
| Messaging | Apache Kafka |
| Security | Spring Security, BCrypt (JWT planned) |
| Containerization | Docker |
| Build Tool | Maven |

## Architecture

The application follows a microservices architecture with independently developed business and infrastructure services.

### Business Services

- **User Service** — User registration, input validation, password encryption, and centralized error handling. Authentication and profile management are planned.
- **Event Service** — Event information and scheduling.
- **Inventory Service** — Seat inventory and availability management.
- **Booking Service** — Booking lifecycle and reservation management.
- **Payment Service** — Payment processing and transaction management.
- **Notification Service** — Booking-related notifications.

### Infrastructure Services

- **API Gateway** — Central entry point and request routing.
- **Config Server** — Centralized application configuration.
- **Discovery Server** — Service registration and discovery using Eureka.
- **Common Library** — Shared error responses, events, API responses, and common components.

## Current Implementation

### User Service

Implemented features:

- User registration REST API.
- Request validation using Jakarta Bean Validation.
- Password hashing using BCrypt.
- Email normalization before persistence.
- Duplicate email detection.
- Custom service-specific error codes.
- Centralized exception handling.
- Standardized API error responses.
- PostgreSQL integration.
- Eureka service registration.

**Registration endpoint:**

`POST /api/v1/users/register`

Successful registration returns `201 Created`.

Duplicate email returns `409 Conflict`, while validation failures return `400 Bad Request`.

Authentication using JWT and additional user management endpoints are planned.

## Key Engineering Challenges

The project is intended to address the following engineering challenges:

- Handling concurrent booking requests.
- Preventing duplicate seat reservations and overselling.
- Managing database transactions and locking.
- Implementing temporary seat reservations.
- Asynchronous communication using Kafka.
- Maintaining consistency across distributed services.
- Designing idempotent operations and reliable event processing.

These capabilities will be implemented and validated incrementally.

## Project Structure

```text
ticket-booking-system/
├── pom.xml
├── docker-compose.yml
├── common-lib/
├── services/
│   ├── pom.xml
│   └── user-service/
└── cloud-infrastructure/
    ├── config-server/
    ├── config-repo/
    └── discovery-server/
```

## Current Implementation Status

| Component | Status |
|---|---|
| Maven Multi-Module Setup | Completed |
| Common Library | Completed |
| Docker Infrastructure | Completed |
| PostgreSQL Setup | Completed |
| Redis Setup | Completed |
| Kafka Setup | Completed |
| Spring Cloud Config Server | Completed |
| Eureka Discovery Server | Completed |
| User Registration API | Completed |
| User Request Validation | Completed |
| Password Hashing | Completed |
| Centralized Error Handling | Completed |
| JWT Authentication | Planned |
| API Gateway | Planned |
| Other Business Microservices | Planned |

*Status reflects implemented and verified functionality, not just planned architecture.*

## Local Development Setup

### Prerequisites

- Java 21
- Maven
- Docker
- Docker Compose

### Clone the repository

```bash
git clone https://github.com/nirmalravidas/ticket-booking-system.git
cd ticket-booking-system
```

### Configure environment variables

```bash
cp .env.example .env
```

Update the credentials in `.env` before starting the infrastructure.

### Start infrastructure

```bash
docker compose up -d
```

### Verify containers

```bash
docker compose ps
```

### Build the project

```bash
mvn clean verify
```

### Build User Service and its dependencies

```bash
mvn -pl services/user-service -am clean compile
```

Individual service startup instructions will be documented as development progresses.

## Engineering Principles

- Separation of concerns
- SOLID principles
- Database-per-service architecture
- Transactional consistency
- Idempotent event processing
- Defensive error handling
- Secure password storage
- Testable and maintainable code

## Project Roadmap

- [x] Project foundation and Maven multi-module setup
- [x] Common library
- [x] Docker infrastructure
- [x] Centralized configuration
- [x] Service discovery
- [x] User registration API
- [x] User request validation
- [x] Password hashing
- [x] Centralized error handling
- [ ] JWT authentication and authorization
- [ ] User profile management
- [ ] API Gateway
- [ ] Event Service
- [ ] Inventory Service
- [ ] Booking Service
- [ ] Payment Service
- [ ] Notification Service
- [ ] Distributed transaction management
- [ ] Concurrency and integration testing
- [ ] Load testing
