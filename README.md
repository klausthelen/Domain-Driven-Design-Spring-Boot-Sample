# Sample Domain Driven Design Project

A Spring Boot application demonstrating Domain-Driven Design (DDD) principles with a clean architecture approach.

## Architecture

This project follows the DDD and Clean Architecture patterns with the following layers:

### 1. Domain Layer
The core business logic layer containing:
- **Entities**: `Product` (Aggregate Root)
- **Value Objects**: `ProductId`, `Money`
- **Enums**: `ProductStatus`
- **Domain Services**: `PricingService`
- **Repository Interfaces**: `ProductRepository`
- **Domain Exceptions**: `DomainException`, `ProductNotFoundException`, `InsufficientStockException`

### 2. Application Layer
Orchestrates business operations:
- **Use Cases**:
  - `CreateProductUseCase`
  - `GetProductByIdUseCase`
  - `GetAllProductsUseCase`
  - `UpdateProductPriceUseCase`
  - `UpdateStockUseCase`
- **DTOs**: Data transfer objects for inter-layer communication

### 3. Infrastructure Layer
Technical implementations:
- **JPA Entities**: Database mappings
- **Repository Implementations**: `ProductRepositoryImpl`
- **Mappers**: Domain ↔ Entity conversion

### 4. Presentation Layer
API endpoints:
- **REST Controllers**: `ProductController`
- **Request/Response Models**
- **Exception Handlers**: `GlobalExceptionHandler`

## Key DDD Concepts Implemented

### Aggregate Root
`Product` is an Aggregate Root that ensures consistency boundaries and business invariants.

### Value Objects
- `Money`: Immutable object representing monetary values with currency
- `ProductId`: Type-safe identifier

### Domain Services
`PricingService` contains domain logic that doesn't naturally fit within entities:
- Tax calculation
- Bulk discount computation
- Average price calculation

### Repository Pattern
Abstracts data persistence with domain-focused interface in the domain layer.

### Use Cases
Each use case represents a single business operation, following the Single Responsibility Principle.

## Technology Stack

- **Java 17**
- **Spring Boot 4.0.0**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Gradle**

## Running the Application

```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080`

## API Endpoints

### Create Product
```http
POST /api/products
Content-Type: application/json

{
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 1200.00,
  "currency": "USD",
  "initialStock": 50
}
```

### Get Product by ID
```http
GET /api/products/{id}
```

### Get All Products
```http
GET /api/products
```

### Update Product Price
```http
PUT /api/products/{id}/price
Content-Type: application/json

{
  "newPrice": 1300.00
}
```

### Add Stock
```http
PUT /api/products/{id}/stock/add
Content-Type: application/json

{
  "quantity": 10
}
```

### Reduce Stock
```http
PUT /api/products/{id}/stock/reduce
Content-Type: application/json

{
  "quantity": 5
}
```

## H2 Console

Access the H2 database console at: `http://localhost:8080/h2-console`

- **JDBC URL**: `jdbc:h2:mem:productdb`
- **Username**: `sa`
- **Password**: (empty)

## Project Structure

```
src/main/java/com/klaus/domain/sriven/develop/project/sample_domain_driven/
├── domain/
│   ├── exception/
│   ├── model/
│   ├── repository/
│   └── service/
├── application/
│   ├── dto/
│   └── usecase/
├── infrastructure/
│   └── persistence/
│       ├── entity/
│       ├── mapper/
│       └── repository/
├── presentation/
│   ├── controller/
│   ├── request/
│   └── response/
└── shared/
```

## Design Principles

1. **Separation of Concerns**: Each layer has distinct responsibilities
2. **Dependency Inversion**: Domain layer has no dependencies on outer layers
3. **Domain-Centric**: Business logic is isolated in the domain layer
4. **Immutability**: Value Objects are immutable
5. **Encapsulation**: Business rules are encapsulated within entities
6. **Type Safety**: Strong typing with Value Objects

## Business Rules

- Product names must be between 1-100 characters
- Prices must be greater than zero
- Stock cannot be negative
- Products automatically go to OUT_OF_STOCK status when stock reaches 0
- Products automatically return to ACTIVE status when stock is replenished

## Future Enhancements

- Domain Events for audit trail
- CQRS pattern implementation
- Event Sourcing
- Integration tests
- API documentation with Swagger/OpenAPI
- Docker containerization
