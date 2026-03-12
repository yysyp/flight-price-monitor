# DB-MQ-Demo

A demo of asynchronous message processing using PostgreSQL as a queue backend, built with Spring Boot 3.3.5.

## Overview

This project demonstrates a database-based message queue implementation that leverages PostgreSQL as a reliable, persistent message store. The system provides message producers (API endpoints) and consumers (scheduled tasks) with full support for retries, message logging, and status tracking.

## Features

- **Message Queue on PostgreSQL**: Reliable, persistent message storage using PostgreSQL
- **Asynchronous Processing**: Scheduled tasks automatically process pending messages
- **Retry Mechanism**: Configurable retry count with exponential backoff
- **Message Logging**: Complete audit trail of all message processing attempts
- **RESTful API**: Full CRUD operations for message management
- **Swagger/OpenAPI Documentation**: Interactive API documentation
- **Unified Response Format**: Consistent API response structure
- **High Test Coverage**: Unit tests with >80% coverage
- **Docker Support**: Easy PostgreSQL setup with Docker Compose

## Technology Stack

- **Java 21**
- **Spring Boot 3.3.5**
- **Spring Data JPA**
- **PostgreSQL 16**
- **Lombok**
- **SpringDoc OpenAPI (Swagger)**
- **JUnit 5 + Mockito**
- **Maven**

## Project Structure

```
db-mq-demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java              # Main application
│   │   │   ├── config/
│   │   │   │   ├── AsyncConfig.java             # Async configuration
│   │   │   │   └── SwaggerConfig.java           # Swagger configuration
│   │   │   ├── controller/
│   │   │   │   └── MessageController.java       # REST API endpoints
│   │   │   ├── dto/
│   │   │   │   ├── ApiResponse.java            # Unified response
│   │   │   │   ├── MessageRequest.java         # Request DTO
│   │   │   │   └── MessageResponse.java        # Response DTO
│   │   │   ├── entity/
│   │   │   │   ├── Message.java                # Message entity
│   │   │   │   └── MessageLog.java             # Message log entity
│   │   │   ├── exception/
│   │   │   │   ├── BusinessException.java       # Custom exception
│   │   │   │   └── GlobalExceptionHandler.java  # Global exception handler
│   │   │   ├── repository/
│   │   │   │   ├── MessageRepository.java       # Message repository
│   │   │   │   └── MessageLogRepository.java    # Message log repository
│   │   │   ├── scheduler/
│   │   │   │   └── MessageScheduler.java       # Message processing scheduler
│   │   │   └── service/
│   │   │       └── MessageService.java         # Business logic
│   │   └── resources/
│   │       └── application.yml                  # Application configuration
│   └── test/
│       ├── java/com/example/demo/
│       │   ├── controller/
│       │   │   └── MessageControllerTest.java   # Controller tests
│       │   └── service/
│       │       └── MessageServiceTest.java      # Service tests
│       └── resources/
│           └── application-test.yml            # Test configuration
├── build.bat                                  # Windows build script
├── build.sh                                   # Linux/Mac build script
├── run.bat                                    # Windows run script
├── run.sh                                     # Linux/Mac run script
├── docker-compose.yml                          # Docker Compose for PostgreSQL
└── pom.xml                                    # Maven configuration
```

## Quick Start

### Prerequisites

- JDK 21
- Maven 3.6+
- PostgreSQL 16 (or use Docker)

### Using Docker for PostgreSQL

1. Start PostgreSQL:
```bash
docker-compose up -d
```

2. Verify PostgreSQL is running:
```bash
docker-compose ps
```

### Manual PostgreSQL Setup

If you prefer manual setup:

1. Create database:
```sql
CREATE DATABASE dbmq;
```

2. Configure connection in `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/dbmq
    username: postgres
    password: postgres
```

### Build and Run

#### Windows
```bash
# Build the project
build.bat

# Run the application
run.bat
```

#### Linux/Mac
```bash
# Build the project
chmod +x build.sh
./build.sh

# Run the application
chmod +x run.sh
./run.sh
```

#### Using Maven Directly
```bash
# Build
mvn clean compile

# Run
mvn spring-boot:run

# Package
mvn clean package
java -jar target/db-mq-demo-1.0.0.jar
```

The application will start on `http://localhost:8080`

## API Documentation

### Swagger UI

Access the interactive API documentation:
```
http://localhost:8080/swagger-ui.html
```

### API Endpoints

#### Create Message
```bash
POST /api/v1/messages
Content-Type: application/json

{
  "topic": "order.created",
  "payload": "{\"orderId\": 12345, \"amount\": 99.99}",
  "headers": "X-Correlation-ID: abc-123",
  "maxRetries": 3
}
```

#### Get All Messages
```bash
GET /api/v1/messages
```

#### Get Message by ID
```bash
GET /api/v1/messages/{id}
```

#### Get Messages by Topic
```bash
GET /api/v1/messages/topic/{topic}
```

#### Get Messages by Status
```bash
GET /api/v1/messages/status/{status}
```

Status values: `PENDING`, `PROCESSING`, `COMPLETED`, `FAILED`, `RETRY`

#### Process Message Manually
```bash
POST /api/v1/messages/{id}/process
```

#### Delete Message
```bash
DELETE /api/v1/messages/{id}
```

## Message Processing Flow

```
1. Producer creates message via API
   ↓
2. Message stored in DB with status PENDING
   ↓
3. Scheduler picks up pending messages every 5 seconds
   ↓
4. Message status changed to PROCESSING
   ↓
5. Message processed (business logic)
   ↓
6a. Success: Status → COMPLETED
6b. Failure (retries remaining): Status → RETRY, increment retryCount
6c. Failure (max retries reached): Status → FAILED
```

## Message Status

| Status | Description |
|---------|-------------|
| PENDING | Message waiting to be processed |
| PROCESSING | Message currently being processed |
| COMPLETED | Message processed successfully |
| FAILED | Message failed after max retries |
| RETRY | Message scheduled for retry |

## Testing

### Run All Tests
```bash
mvn test
```

### Run Tests with Coverage
```bash
mvn clean test jacoco:report
```

Coverage report: `target/site/jacoco/index.html`

### Run Specific Test
```bash
mvn test -Dtest=MessageServiceTest
```

## Configuration

### Application Configuration

Edit `src/main/resources/application.yml`:

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/dbmq
    username: postgres
    password: postgres

message:
  queue:
    scheduler:
      enabled: true
      fixed-rate: 5000  # Process every 5 seconds
    processing:
      timeout: 30000    # 30 seconds timeout
      max-retries: 3    # Default max retries
```

## Message Retry Logic

Messages that fail processing are automatically retried:

1. **First failure**: Status → RETRY, retryCount = 1
2. **Subsequent failures**: Increment retryCount
3. **Max retries exceeded**: Status → FAILED

You can simulate a failed message by including "fail" in the payload:
```json
{
  "topic": "test",
  "payload": "This will fail - includes 'fail' keyword"
}
```

## Monitoring

### Health Check
```bash
curl http://localhost:8080/actuator/health
```

### Application Info
```bash
curl http://localhost:8080/actuator/info
```

### Metrics
```bash
curl http://localhost:8080/actuator/metrics
```

## Development Guidelines

This project follows these development rules:

- Code style: 4 spaces indentation, English for all code/comments
- Time types: Uses `Instant` for UTC time
- Entity fields: Includes `createdAt`, `createdBy`, `updatedAt`, `updatedBy`
- API responses: Unified format with success, code, message, timestamp, traceId, data
- Exception handling: Custom business exceptions, no stack traces to clients
- Test coverage: >80% for core business logic
- Database: H2 for tests, PostgreSQL for production

## Architecture Highlights

### Concurrency Safety
- Thread-safe message processing using Spring's `@Async`
- Database-level locking via JPA transactions
- Optimistic concurrency control

### Error Handling
- Global exception handler for consistent error responses
- Separate business exceptions from system exceptions
- Detailed logging without exposing internals

### Observability
- TraceId in all API responses
- Comprehensive logging at INFO/DEBUG levels
- Message log table for audit trail

## Production Considerations

For production deployment, consider:

1. **Database Connection Pooling**: Configure HikariCP settings
2. **Message Batching**: Process multiple messages in a transaction
3. **Dead Letter Queue**: Implement DLQ for permanently failed messages
4. **Monitoring**: Integrate with Prometheus/Grafana
5. **Security**: Add authentication/authorization
6. **Scaling**: Run multiple instances with proper leader election

## License

MIT License

## Author

Developer

---

**Note**: This is a demonstration project. For production use, consider dedicated message queue systems like RabbitMQ, Kafka, or AWS SQS for high-throughput scenarios.
