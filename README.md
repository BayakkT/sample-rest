# sample-rest

Contract-first calculator API on Java 21 and Spring Boot. Addition is the first operation. Each operation has its own service.

## Contract

The HTTP contract lives in `src/main/resources/openapi/calculator-api.yaml`. The Maven build generates the API interface and models from that file. Hand-written code implements the interface and does not edit generated sources.

`POST /operations/addition`

```json
{ "left": 2, "right": 3 }
```

```json
{ "result": 5 }
```

## Run

```bash
mvn test
mvn spring-boot:run
```

Swagger UI is served at `http://localhost:8080/swagger-ui.html`.

## Tests

Unit tests for `AdditionService` were written before the implementation. They cover positive, negative, zero, and decimal operands, and they reject a missing operand. `AdditionControllerTest` checks that the HTTP contract delegates to that service.

## Next operation

1. Add a path and schemas to the OpenAPI file.
2. Write a unit test for a new service, then implement the service.
3. Implement the generated API interface and delegate to that service.
