# First Java CRUD REST

Simple Java and Spring Boot application for managing customers. Data is stored in an in-memory list. The list resets when the application stops.

## Running the application

Java 17 or newer and Maven 3.6.3 or newer are required.

Run this command from the project root:

```text
mvn spring-boot:run
```

After startup, open:

- Main page: http://localhost:8080/
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## REST API

All API requests and responses use JSON.

| Method | Endpoint | Action |
| --- | --- | --- |
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{id}` | Get a customer by ID |
| POST | `/api/customers` | Create a customer, returns `201 Created` |
| PUT | `/api/customers/{id}` | Update a customer |
| DELETE | `/api/customers/{id}` | Delete a customer, returns `204 No Content` |
| GET | `/api/customers?name=John` | Search by first or last name |
| GET | `/api/info` | Get application and student information |

Send JSON like this to create or update a customer:

```json
{
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com"
}
```

If a customer is not found, the API returns `404 Not Found`. Empty names and an invalid email return `400 Bad Request`.

The `/api/info` endpoint is public and does not require authentication. It returns `studentId`, `applicationName`, and `version`.
