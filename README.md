# Microservices Architecture with Spring Boot

## Overview

This is a comprehensive microservices architecture project built with Spring Boot 3.2.5 and Java 17. The project demonstrates modern distributed system patterns using Spring Cloud 2023.0.1, featuring service discovery, API gateway, distributed tracing, and event-driven communication.

## Architecture

The system consists of 8 microservices working together to provide a complete e-commerce solution:

1. **Config Server**
   - Centralized configuration management using Spring Cloud Config Server
   - Provides configuration to all microservices from a single source

2. **Discovery Service (Eureka)**
   - Service registry and discovery using Netflix Eureka
   - Enables dynamic service location and load balancing

3. **API Gateway**
   - Single entry point for all client requests
   - Uses Spring Cloud Gateway for routing and cross-cutting concerns
   - Implements circuit breaker pattern and distributed tracing

4. **Customer Service**
   - Manages customer data and operations
   - Handles customer registration, profile management, and address management

5. **Product Service**
   - Manages product catalog and inventory
   - Handles product CRUD operations and category management

6. **Order Service**
   - Processes and manages orders
   - Coordinates with Product and Payment services
   - Publishes order events via Kafka

7. **Payment Service**
   - Handles payment processing
   - Supports multiple payment methods
   - Publishes payment confirmation events

8. **Notification Service**
   - Sends notifications via email
   - Consumes events from Kafka (order and payment confirmations)
   - Uses template-based email generation

## Technology Stack

- **Framework**: Spring Boot 3.2.5
- **Cloud**: Spring Cloud 2023.0.1
- **Service Discovery**: Netflix Eureka
- **API Gateway**: Spring Cloud Gateway
- **Configuration**: Spring Cloud Config Server
- **Messaging**: Apache Kafka
- **Database**: PostgreSQL, MongoDB
- **Tracing**: Zipkin
- **Build Tool**: Maven
- **Java Version**: 17

## Features

- ✅ **Service Discovery**: Automatic service registration and discovery
- ✅ **Centralized Configuration**: Single source of truth for all configurations
- ✅ **API Gateway**: Unified entry point with routing and filtering
- ✅ **Distributed Tracing**: End-to-end request tracing with Zipkin
- ✅ **Circuit Breaker**: Fault tolerance and resilience patterns
- ✅ **Event-Driven Architecture**: Asynchronous communication via Kafka
- ✅ **Database Integration**: PostgreSQL for relational data, MongoDB for documents
- ✅ **Email Notifications**: Template-based email notifications

## Prerequisites

- Java 17 or later
- Maven 3.6+
- Docker Desktop (for infrastructure services)

## Quick Start

### 1. Start Infrastructure Services

```powershell
docker-compose up -d
```

This starts:
- PostgreSQL (port 5432)
- MongoDB (port 27017)
- Kafka (port 9092)
- Zookeeper (port 22181)
- Zipkin (port 9411)
- MailDev (port 1080, 1025)

### 2. Start Microservices

Start services in the following order (each in a separate terminal):

**Terminal 1: Config Server**
```powershell
cd services\config-server
mvn spring-boot:run
```

**Terminal 2: Discovery Service**
```powershell
cd services\discovery
mvn spring-boot:run
```

**Terminal 3: API Gateway**
```powershell
cd services\gateway
mvn spring-boot:run
```

**Terminal 4-8: Other Services**
```powershell
cd services\customer
mvn spring-boot:run

cd services\product
mvn spring-boot:run

cd services\order
mvn spring-boot:run

cd services\payment
mvn spring-boot:run

cd services\notification
mvn spring-boot:run
```

### 3. Access Services

- **Eureka Dashboard**: http://localhost:8761
- **API Gateway**: http://localhost:8080
- **Zipkin Tracing**: http://localhost:9411
- **MailDev**: http://localhost:1080

## API Endpoints

### Customer Service
- `POST /api/customers` - Create customer
- `GET /api/customers/{id}` - Get customer by ID
- `GET /api/customers` - Get all customers

### Product Service
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create product
- `POST /api/products/purchase` - Purchase products

### Order Service
- `POST /api/orders` - Create order
- `GET /api/orders/{id}` - Get order by ID
- `GET /api/orders` - Get all orders

### Payment Service
- `POST /api/payments` - Process payment
- `GET /api/payments/{id}` - Get payment by ID

## Project Structure

```
microservices-springboot-techcorp/
├── services/
│   ├── config-server/      # Configuration server
│   ├── discovery/           # Eureka server
│   ├── gateway/             # API Gateway
│   ├── customer/            # Customer service
│   ├── product/             # Product service
│   ├── order/               # Order service
│   ├── payment/             # Payment service
│   └── notification/        # Notification service
├── docker-compose.yml       # Infrastructure services
└── README.md
```

## Configuration

Each microservice has its own `application.yml` file. The Config Server manages centralized configurations in `services/config-server/src/main/resources/configurations/`.

## Development

### Building the Project

```powershell
# Build all services
cd services\<service-name>
mvn clean install
```

### Running Tests

```powershell
cd services\<service-name>
mvn test
```

## Deployment

Each microservice can be containerized using Docker:

```powershell
cd services\<service-name>
docker build -t <service-name>:latest .
docker run -d -p <port>:<port> <service-name>:latest
```

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is open source and available for educational purposes.

## Contact

For questions or issues, please open an issue in this repository.
