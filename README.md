# Spring Boot Microservices with Hexagonal Architecture

This project is a complete local microservices development environment built using **Spring Boot 3.x (Java 17)**, **RabbitMQ**, **PostgreSQL**, and orchestration via **Docker Compose**.

The business domain consists of an **asynchronous order-to-payment lifecycle (Saga Pattern)** using **Hexagonal Architecture (Ports and Adapters)**.

---

## 🏗️ Architecture Design

Both microservices (`order-service` and `payment-service`) are structured using **Hexagonal Architecture (Ports and Adapters)** to decouple business logic from external frameworks:

1. **Domain Core**: Contains pure business rules, entities (`Order`, `OrderItem`, `Payment`), and logic. It has **zero framework/Spring dependencies**.
2. **Ports (In/Out)**: Inbound ports define use-case boundaries (API/Drivers), while outbound ports define external service integrations (SPI/Driven).
3. **Adapters (In/Out)**:
   - **Inbound Adapters**: REST controllers (`OrderRestController`) and Message Listeners (`OrderEventConsumer`, `PaymentEventConsumer`).
   - **Outbound Adapters**: JPA persistence wrappers (`OrderRepositoryAdapter`) and RabbitMQ event publishers (`OrderEventPublisherAdapter`).

### Microservice Saga Workflow
```
[User POST /api/orders] 
       │
       ▼
 [order-service] ──(Publish: order.created)──> [RabbitMQ Exchange]
       │                                              │
       ▼ (saves Order PENDING to order_db)            ▼ (consumes event)
                                               [payment-service]
                                                      │
                                                      ▼ (saves Payment to payment_db)
 [order-service] <──(Publish: payment.completed)──────┘
       │
       ▼ (updates Order to PAID or FAILED)
```

---

## 🛠️ Tech Stack & Ports

- **Order Service**: Running on port `8081`
- **Payment Service**: Running on port `8082`
- **RabbitMQ Dashboard**: Accessible at `http://localhost:15672` (Credentials: `guest` / `guest`)
- **Order DB**: PostgreSQL running internally inside container, mapped to host port `5433`
- **Payment DB**: PostgreSQL running internally inside container, mapped to host port `5434`

---

## 🚀 How to Run

Since the compilation and dependency gathering are integrated into a multi-stage Docker build, you only need **Docker** installed on your system.

### 1. Compile and Start Containers
From the root folder where `docker-compose.yml` resides:

```bash
# Build the microservices containers
docker compose build

# Start the databases, broker, and microservices
docker compose up -d
```

### 2. Verify Services are Running
Ensure all 5 containers are running properly:
```bash
docker compose ps
```

---

## 🧪 Testing the Integration Flow

### 1. Create a Successful Order (Amount <= 1000.00)
Run this command to create an order of `99.80` (well within payment limits):

```bash
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "Gabriel",
    "items": [
      {
        "productId": "prod-123",
        "price": 49.90,
        "quantity": 2
      }
    ]
  }'
```

**Expected HTTP Response (Status 201 Created):**
```json
{
  "id": 1,
  "customerName": "Gabriel",
  "status": "PENDING",
  "items": [
    {
      "productId": "prod-123",
      "price": 49.90,
      "quantity": 2
    }
  ],
  "totalAmount": 99.80
}
```

Wait 1-2 seconds for RabbitMQ to deliver the event to the `payment-service`, process payment, and notify `order-service` back. Then, fetch the order:

```bash
curl http://localhost:8081/api/orders/1
```

**Expected Output (Status updated to PAID):**
```json
{
  "id": 1,
  "customerName": "Gabriel",
  "status": "PAID",
  "items": [
    {
      "productId": "prod-123",
      "price": 49.90,
      "quantity": 2
    }
  ],
  "totalAmount": 99.80
}
```

---

### 2. Create a Failed Order (Amount > 1000.00)
To test the error-handling saga path, create an order whose total exceeds `1000.00` to trigger a simulated credit limit denial:

```bash
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "Gabriel High Limit",
    "items": [
      {
        "productId": "prod-lux",
        "price": 1200.00,
        "quantity": 1
      }
    ]
  }'
```

Check the order status after processing:

```bash
curl http://localhost:8081/api/orders/2
```

**Expected Output (Status updated to FAILED):**
```json
{
  "id": 2,
  "customerName": "Gabriel High Limit",
  "status": "FAILED",
  "items": [
    {
      "productId": "prod-lux",
      "price": 1200.00,
      "quantity": 1
    }
  ],
  "totalAmount": 1200.00
}
```

---

## 📊 Viewing Logs
To see the Hexagonal Architecture adapters communicating in real time:

```bash
# Monitor the order service logs
docker compose logs -f order-service

# Monitor the payment service logs
docker compose logs -f payment-service
```
