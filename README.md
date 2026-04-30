# MarketPulse-AI

<p align="center">
  <strong>AI-powered microservices platform for product feedback intelligence</strong><br/>
  Transform raw user feedback into actionable product insights with secure, scalable Spring Boot services.
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-17%2F21-orange"/>
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-3.2.5-6DB33F"/>
  <img alt="Spring Cloud" src="https://img.shields.io/badge/Spring%20Cloud-2023.0.1-blue"/>
  <img alt="Architecture" src="https://img.shields.io/badge/Architecture-Microservices-8A2BE2"/>
  <img alt="License" src="https://img.shields.io/badge/License-MIT-lightgrey"/>
</p>

## Overview

MarketPulse-AI is a distributed backend system that helps teams monitor product health by processing customer feedback across multiple stages:

- Product and user management
- Feedback capture and summary
- Issue analysis (patterns, sentiment, trends)
- Insight generation with AI-driven summaries

The platform is built with Spring Boot microservices, API Gateway, Eureka Service Discovery, and OpenFeign for service-to-service communication.

## Key Features

- Secure authentication with JWT
- Centralized request routing via API Gateway
- Role-aware authorization using propagated identity headers
- Independent domain services (User, Product, Feedback, Analysis, Insight)
- Service discovery and dynamic registration with Eureka
- AI-generated summary recommendations through Spring AI + Vertex Gemini
- Swagger/OpenAPI support in multiple services

## System Architecture

```mermaid
flowchart LR
    C[Client / Frontend] --> G[API Gateway :8080]
    G --> A[Auth Service :8081]
    G --> U[User Service :8082]
    G --> P[Product Service :8083]
    G --> F[Feedback Service :8084]
    G --> AN[Analysis Service :8085]
    G --> I[Insight Service :8086]

    U --> A
    F --> P
    AN --> F
    I --> AN

    A --> E[Eureka Service Registry :8761]
    U --> E
    P --> E
    F --> E
    AN --> E
    I --> E
    G --> E
```

## Repository Structure

```text
MarketPulse-AI/
├── api-gateway/
├── service-registery/
├── auth-service/
├── user-service/
├── product-service/
├── feedback-service/
├── analysis-service/
└── insight-service/
```

## Tech Stack

- Java 17/21
- Spring Boot 3.2.5
- Spring Cloud (Gateway, Eureka, OpenFeign)
- Spring Security + JJWT
- Spring Data JPA + MySQL
- SpringDoc OpenAPI
- Spring AI (Vertex AI Gemini)
- Maven

## Services and Ports

| Service | Purpose | Default Port |
|---|---|---:|
| API Gateway | Entry point, JWT validation, request forwarding | 8080 |
| Auth Service | Register/login, token issuance, auth store | 8081 |
| User Service | User profile operations | 8082 |
| Product Service | Product catalog management | 8083 |
| Feedback Service | Feedback CRUD and summaries | 8084 |
| Analysis Service | Feedback analytics and categorization | 8085 |
| Insight Service | Health score, risk alerts, AI insight text | 8086 |
| Service Registry | Eureka discovery server | 8761 |

## Request Flow

1. Client sends request to API Gateway.
2. Gateway validates JWT (except public auth endpoints).
3. Gateway injects identity headers (X-USERNAME, X-ROLE).
4. Target service enforces authorization rules.
5. For advanced insights, service chain executes:
   - Product -> Feedback -> Analysis -> Insight

## Prerequisites

- Java 21 recommended (some modules currently target Java 17)
- Maven 3.9+
- MySQL 8+
- Internet access for dependencies and optional AI provider calls

## Local Setup

### 1) Clone the repository

```bash
git clone <your-repo-url>
cd MarketPulse-AI
```

### 2) Configure databases

Create MySQL schemas used by services:

- authdb
- userdb
- marketpulse_product_db
- marketpulse_feedback_db
- marketpulse_analysis_db
- marketpulse_insight_db

### 3) Externalize secrets (recommended)

Move sensitive values from application properties into environment variables, for example:

- JWT_SECRET
- DB_USERNAME
- DB_PASSWORD
- VERTEX_PROJECT_ID
- GOOGLE_APPLICATION_CREDENTIALS

### 4) Start services in order

Recommended startup sequence:

1. service-registery
2. api-gateway
3. auth-service
4. user-service
5. product-service
6. feedback-service
7. analysis-service
8. insight-service

Windows (run in each service folder):

```bat
mvnw.cmd spring-boot:run
```

## API Documentation

Where enabled, Swagger UI is typically available at:

- http://localhost:<service-port>/swagger-ui.html

## Security Notes

- JWT validation is centralized in the gateway.
- Downstream services consume role and username via request headers.
- Public endpoints are limited to auth register/login.
- For production:
  - use environment-managed secrets
  - enforce CORS origin allowlist
  - enable HTTPS/TLS at ingress

## Testing

Run tests for a service:

```bat
mvnw.cmd test
```

## Production Hardening Checklist

- Standardize all services on Java 21
- Add centralized logging and tracing (OpenTelemetry)
- Add circuit breakers/retries (Resilience4j)
- Add containerization and orchestration (Docker/Kubernetes)
- Add CI/CD pipelines with quality gates
- Add monitoring and alerting dashboards

## Resume/Portfolio Value

This project demonstrates:

- Real-world microservices decomposition
- Secure distributed API design
- Inter-service communication patterns
- Domain-driven analytics pipelines
- AI integration in enterprise backend workflows

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit clean, focused changes
4. Open a pull request with a clear description

## License

MIT License. Update this section if your repository uses a different license.
