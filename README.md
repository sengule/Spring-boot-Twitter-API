# Twitter Web Application

> **⚠️ Important Note: This is a starter project for learning and development purposes.**
> 
> This Twitter API clone is designed as a learning project to demonstrate microservices architecture concepts. Some design decisions and implementations may not follow production best practices. For example:
> - Using SQL databases for timeline generation (typically not suitable for high-volume social media applications)
> - Simplified security implementations
> - Basic error handling and validation
> 
> This project serves as a foundation that can be enhanced with proper production-ready features, optimized data storage solutions (like Redis for timelines), advanced caching strategies, and enterprise-grade security measures.

A microservices-based Twitter clone built with Spring Boot, featuring a scalable architecture that handles user management, authentication, tweet creation, following relationships, and timeline generation.

## 🏗️ System Architecture

![Basic Architecture](basic-architecture.png)

The application follows a microservices architecture pattern with the following key components:

- **API Gateway**: Single entry point for all client requests with routing and authentication
- **Service Registry**: Centralized service discovery using Netflix Eureka
- **Microservices**: Independent services handling specific business domains
- **Message Queue**: Kafka-based event-driven communication between services
- **Databases**: PostgreSQL databases for each service (data isolation)

## 🚀 Microservices Overview

| Service | Purpose | Description |
|---------|---------|-------------|
| [**API Gateway**](./api-gateway) | Request Routing & Security | Central entry point that routes requests to appropriate services, handles authentication via JWT, and provides a unified API interface |
| [**Auth Service**](./auth-service) | Authentication & Authorization | Manages user registration, login, JWT token generation, and user authentication |
| [**User Service**](./user-service) | User Management | Handles user profile management, user information, and user-related operations |
| [**Tweet Service**](./tweet-service) | Tweet Operations | Manages tweet creation, deletion, and retrieval operations |
| [**Following Service**](./following-service) | Social Relationships | Handles follow/unfollow operations and manages user relationships |
| [**Timeline Fanout Service**](./timeline-fanout-service) | Timeline Distribution | Distributes tweets to followers' timelines using event-driven architecture |
| [**Timeline Service**](./timeline-service) | Timeline Retrieval | Provides timeline data for users, aggregating tweets from followed users |
| [**Service Registry**](./twitter-service-registry) | Service Discovery | Netflix Eureka server for service registration and discovery |

## 🔌 Service Ports

| Service | Port | Description |
|---------|------|-------------|
| **API Gateway** | 8765 | Main entry point for all API requests |
| **Service Registry** | 8761 | Eureka server for service discovery |
| **Auth Service** | 8090 | Authentication endpoints |
| **User Service** | 8091 | User management endpoints |
| **Tweet Service** | 8092 | Tweet operation endpoints |
| **Following Service** | 8093 | Follow/unfollow endpoints |
| **Timeline Service** | 8094 | Timeline retrieval endpoints |
| **Timeline Fanout Service** | 8095 | Timeline distribution service |

## 🛠️ Technology Stack

### Core Technologies
- **Java**: 21 (LTS)
- **Spring Boot**: 3.5.0
- **Spring Cloud**: 2025.0.0
- **Spring Security**: Latest (included in Spring Boot)
- **Spring Data JPA**: Latest (included in Spring Boot)

### Database
- **PostgreSQL**: Primary database for all services
- **Hibernate**: JPA implementation with auto-DDL

### Message Queue
- **Apache Kafka**: Event-driven communication between services
- **Spring Kafka**: Kafka integration for Spring Boot

### Service Discovery & Gateway
- **Netflix Eureka**: Service registry and discovery
- **Spring Cloud Gateway**: API gateway with routing capabilities
- **OpenFeign**: Declarative HTTP client for service-to-service communication

### Security
- **JWT (JSON Web Tokens)**: Stateless authentication
- **Spring Security**: Security framework integration

### Build Tools
- **Gradle**: Build automation with Kotlin DSL
- **Lombok**: Reduces boilerplate code

### Additional Libraries
- **Jackson**: JSON serialization/deserialization
- **WebFlux**: Reactive programming support (API Gateway)

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- PostgreSQL database
- Apache Kafka (see setup instructions below)
- Gradle (or use the included Gradle wrapper)

### Kafka Setup
This project requires Apache Kafka for event-driven communication between services. You have two options:

#### Option 1: Docker (Recommended for development)
```bash
# Pull and run Kafka with Zookeeper
docker run -d --name zookeeper -p 2181:2181 confluentinc/cp-zookeeper:latest
docker run -d --name kafka -p 9092:9092 --link zookeeper:zookeeper confluentinc/cp-kafka:latest

# Or use docker-compose (create a docker-compose.yml file):
version: '3'
services:
  zookeeper:
    image: confluentinc/cp-zookeeper:latest
    environment:
      ZOOKEEPER_CLIENT_PORT: 2181
    ports:
      - "2181:2181"
  
  kafka:
    image: confluentinc/cp-kafka:latest
    depends_on:
      - zookeeper
    environment:
      KAFKA_BROKER_ID: 1
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 1
    ports:
      - "9092:9092"
```

#### Option 2: Local Installation
Download and install Kafka from [Apache Kafka Downloads](https://kafka.apache.org/downloads)

**Note**: If you don't have Kafka running, the application will fail to start. Make sure Kafka is running on `localhost:9092` before starting the services.

### Quick Start
1. Start PostgreSQL and create the required databases
2. **Start Apache Kafka** (see Kafka Setup section above)
3. Start the Service Registry: `./twitter-service-registry/gradlew bootRun`
4. Start all microservices
5. Start the API Gateway: `./api-gateway/gradlew bootRun`

**Important**: Make sure Kafka is running on `localhost:9092` before starting any microservices, otherwise they will fail to start with connection errors.

### Database Setup
Create the following databases:
- `usercredb` (for auth-service)
- `userdb` (for user-service)
- `tweetdb` (for tweet-service)
- `followdb` (for following-service)
- `timelinefanoutdb` (for timeline-fanout-service)

## 🔄 Service Communication

- **Synchronous**: REST APIs via HTTP
- **Asynchronous**: Event-driven communication via Kafka
- **Service Discovery**: Netflix Eureka for dynamic service location
- **Load Balancing**: Client-side load balancing with Spring Cloud

## 🔐 Security Features

- JWT-based authentication
- Service-to-service communication security

## 📊 Monitoring & Observability

- Service health checks via Eureka
- Application metrics via Spring Boot Actuator


**Note**: This is a development version. For production deployment, ensure proper security configurations, environment variables, and monitoring are in place.
