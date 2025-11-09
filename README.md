# Order Processing System

Spring Boot-based order processing take-home assignment.

## Run

1. Build:
   mvn clean package

2. Run:
   java -jar target/order-processing-system-0.0.1-SNAPSHOT.jar

API base: http://localhost:8085/api/orders

## Endpoints

- POST /api/orders
  body:
  {
  "customerName": "Rishav",
  "items": [
  { "productId":"p1", "name":"Item1", "quantity":2, "price":10.5 }
  ]
  }

- GET /api/orders/{id}
- GET /api/orders?status=PENDING
- PUT /api/orders/{id}/status
  body: { "status": "SHIPPED" }
- POST /api/orders/{id}/cancel

## Scheduler
Every 5 minutes PENDING orders are auto-promoted to PROCESSING. Controlled via application.yml property:
`order.scheduler.pending-to-processing-interval-ms`

## Tests
mvn test
