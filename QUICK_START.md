# Quick Start Guide

## Prerequisites

- **Java 17+** (Check with: `java -version`)
- **Maven 3.6+** (Check with: `mvn -version`)
- **Docker Desktop** (for PostgreSQL, MongoDB, Kafka, etc.)

## Step 1: Start Infrastructure Services

Open a terminal and run:

```powershell
docker-compose up -d
```

This will start:
- PostgreSQL (port 5432)
- MongoDB (port 27017)
- Kafka (port 9092)
- Zookeeper (port 22181)
- Zipkin (port 9411)
- MailDev (port 1080, 1025)

Wait for all containers to be healthy (check with: `docker ps`)

## Step 2: Start Microservices (in order)

Open **separate terminal windows** for each service:

### Terminal 1: Config Server
```powershell
cd services\config-server
mvn spring-boot:run
```
Wait for: "Started ConfigServerApplication" (port 8888)

### Terminal 2: Discovery Service (Eureka)
```powershell
cd services\discovery
mvn spring-boot:run
```
Wait for: "Started DiscoveryApplication" (port 8761)
- Check dashboard: http://localhost:8761

### Terminal 3: Gateway Service
```powershell
cd services\gateway
mvn spring-boot:run
```
Wait for: "Started GatewayApplication" (port 8080)

### Terminal 4: Customer Service
```powershell
cd services\customer
mvn spring-boot:run
```

### Terminal 5: Product Service
```powershell
cd services\product
mvn spring-boot:run
```

### Terminal 6: Order Service
```powershell
cd services\order
mvn spring-boot:run
```

### Terminal 7: Payment Service
```powershell
cd services\payment
mvn spring-boot:run
```

### Terminal 8: Notification Service
```powershell
cd services\notification
mvn spring-boot:run
```

## Step 3: Verify Services

1. **Eureka Dashboard**: http://localhost:8761
   - You should see all services registered

2. **API Gateway**: http://localhost:8080
   - Gateway routes requests to appropriate services

3. **Zipkin Tracing**: http://localhost:9411
   - View distributed traces

## Testing the Application

### Create a Customer
```powershell
curl -X POST http://localhost:8080/api/customers `
  -H "Content-Type: application/json" `
  -d '{"firstName":"John","lastName":"Doe","email":"john@example.com"}'
```

### Get Products
```powershell
curl http://localhost:8080/api/products
```

### Create an Order
```powershell
curl -X POST http://localhost:8080/api/orders `
  -H "Content-Type: application/json" `
  -d '{"customerId":1,"orderLines":[{"productId":1,"quantity":2}]}'
```

## Troubleshooting

### Services not registering with Eureka?
- Make sure Config Server is running first
- Make sure Discovery Service is running before other services
- Check application.yml for correct Eureka server URL

### Port already in use?
- Check what's using the port: `netstat -ano | findstr :8080`
- Kill the process or change the port in application.yml

### Docker containers not starting?
- Make sure Docker Desktop is running
- Check logs: `docker-compose logs`

## Stopping Services

1. Stop all microservices (Ctrl+C in each terminal)
2. Stop Docker containers: `docker-compose down`

