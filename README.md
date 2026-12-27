# High-Concurrency Ticket Booking System

A backend system designed to handle concurrent ticket reservations using Java, Spring Boot, and Microservices Architecture.

The project focuses on reliable seat inventory management, concurrent booking requests, distributed communication, and consistency across services.

## Overview

The goal of this project is to design and build a scalable ticket booking backend where multiple users can attempt to reserve the same seats concurrently without creating duplicate bookings or overselling available inventory.

The system is being developed incrementally, with an emphasis on clean architecture, transaction management, distributed systems concepts, and practical backend engineering.

## Technology Stack

| Category | Technology |
|---|---|
| Language | Java 21 |
| Backend Framework | Spring Boot |
| Microservices | Spring Cloud |
| Service Discovery | Netflix Eureka |
| Configuration Management | Spring Cloud Config |
| Database | PostgreSQL |
| Caching | Redis |
| Messaging | Apache Kafka |
| Containerization | Docker |
| Build Tool | Maven |

## Architecture

The application follows a microservices architecture.

### Planned Business Services

- **User Service** — User registration, authentication, and profile management.
- **Event Service** — Event information and scheduling.
- **Inventory Service** — Seat inventory and availability management.
- **Booking Service** — Booking lifecycle and reservation management.
- **Payment Service** — Payment processing and transaction management.
- **Notification Service** — Booking-related notifications.

### Infrastructure Services

- **API Gateway** — Central entry point and request routing.
- **Config Server** — Centralized application configuration.
- **Discovery Server** — Service registration and discovery using Eureka.
- **Common Library** — Shared utilities and common components.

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
└── cloud/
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
| API Gateway | Planned |
| Business Microservices | Planned |

*Status reflects the current development stage and will be updated as components are implemented and verified.*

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

Additional instructions for starting individual services will be maintained as the implementation progresses.

## Engineering Principles

- Separation of concerns
- SOLID principles
- Database-per-service architecture
- Transactional consistency
- Idempotent event processing
- Defensive error handling
- Testable and maintainable code

## Project Roadmap

- [x] Project foundation and Maven multi-module setup
- [x] Common library
- [x] Docker infrastructure
- [x] Centralized configuration
- [x] Service discovery
- [ ] API Gateway
- [ ] User Service
- [ ] Event Service
- [ ] Inventory Service
- [ ] Booking Service
- [ ] Payment Service
- [ ] Notification Service
- [ ] Distributed transaction management
- [ ] Concurrency and integration testing
- [ ] Load testing