# Employee Management System
REST API and web page to manage employees. Java 17, Spring Boot, Spring Data JPA, MySQL, Maven.

## Run
1. Start MySQL.
2. Set DB_PASSWORD (and DB_USER if not root).
3. Run `mvn spring-boot:run` and open http://localhost:8080

## API
- GET /api/employees?name=&page=0&size=10&sort=name
- GET /api/employees/{id}
- POST /api/employees
- PUT /api/employees/{id}
- DELETE /api/employees/{id}

## Test
`mvn test`
