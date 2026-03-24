# Java Order Orchestration Service

Enterprise-style Spring Boot backend for orchestrating order lifecycle across validation, pricing, and fulfillment steps.

## Why this project is strong

- Layered architecture (`api`, `service`, `domain`, `infra`)
- Business workflow orchestration with explicit state transitions
- API validation and predictable error handling
- Unit and integration tests
- Dockerized run and GitHub Actions CI

## Tech Stack

- Java 21
- Spring Boot 3
- Maven
- JUnit 5 / MockMvc
- Docker
- GitHub Actions

## API

- `POST /api/orders` - create a new order
- `POST /api/orders/{id}/advance` - move order to next workflow stage
- `GET /api/orders/{id}` - fetch order details
- `GET /api/orders` - list all orders

## Run

```bash
mvn spring-boot:run
```

## Test

```bash
mvn test
```
