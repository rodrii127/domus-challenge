# Solution developed for Domus Back-End Developer Challenge.

## Description 

This solution has been developed by Rodrigo Rodriguez in order to satisfy the challenge for Domus Back-end Developer.

It exposes RESTful endpoints using **Jersey** and **JAX-RS** with a clean layered architecture.  
The service is designed to be modular, testable, and easily maintainable.

---

## Tech Stack
- **Jersey (JAX-RS)** → For defining and handling HTTP endpoints.
- **Maven** → Dependency manager and build tool.
- **Swagger (OpenAPI 3)** → Auto-generated API documentation.
- **WebClient** → For performing non-blocking HTTP calls to external services.
- **WireMock** → To simulate external APIs in tests.

---

## Project Structure
The project is organized into **four main packages**:

### 1. `config`
- Contains all the configuration classes (Jersey, Swagger/OpenAPI setup).
- Beans and application-wide setup.
- Exception handling:
  - Custom internal exceptions.
  - Exception mappers that return standardized error responses to clients.

### 2. `resources`
- Defines the API endpoints.
- Contains the JAX-RS resource classes implementing each endpoint.

### 3. `services`
- **Business logic layer**.
- Encapsulates domain logic and external service calls.
- Uses **WebClient** for external HTTP calls.
- Separation ensures low coupling between resources and service layer.

### 4. `model`
- Contains **DTOs** used in request/response payloads.
- Implemented as **Java records** → immutable POJOs, simple and concise.
- Request DTOs contain **validation annotations** to ensure data integrity before processing.

---

## Error Handling
- Exceptions are well-structured in `config.exception`.
- Mappers translate internal exceptions and validation errors into **graceful, meaningful API responses**.

---

## Testing
Located under the `test` package:

- **Validation Tests**
  - Validate the correctness of incoming requests (DTO validations).
  - Covers both successful and failing cases.

- **Business Logic Tests**
  - Validate threshold rules when searching for directors.
  - Ensure both success and error paths are tested.

- **External Calls Simulation**
  - Uses **WireMock** to simulate the external API responses.

---

## API Documentation
- Swagger (OpenAPI 3) is enabled.
- After running the application, you can access the documentation at: http://localhost:8080/swagger-ui/index.html

## 🚀 How to Run

```bash
# build project
mvn clean install

# run locally
mvn spring-boot:run