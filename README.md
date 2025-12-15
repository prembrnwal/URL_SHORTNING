# URL_SHORTNING

Spring Boot URL shortener demo. Generates short links, stores them in H2 (in-memory), enforces expiration, and redirects.

## Tech Stack
- Java 17
- Spring Boot 4.0.0 (web, data-jpa, h2 console)
- H2 in-memory DB
- Guava 20.0 (hashing)
- Commons Lang3 3.0

## Getting Started
1) Prerequisites: JDK 17+, Maven (or use included `mvnw` scripts).
2) Install deps & run:
   ```bash
   ./mvnw spring-boot:run
   ```
   or
   ```bash
   mvnw.cmd spring-boot:run
   ```
3) H2 console: `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:testdb`
   - User: `sa`
   - Password: (blank)

## Configuration (`src/main/resources/application.properties`)
- `spring.datasource.url=jdbc:h2:mem:testdb`
- `spring.jpa.hibernate.ddl-auto=update`
- `spring.h2.console.enabled=true`

## API
### Create short link
- `POST /generate`
- Body (JSON):
  ```json
  {
    "url": "https://example.com",
    "expirationDate": "2025-12-31T23:59:59" // optional; default +60s
  }
  ```
- Success: `UrlResponseDto` with `originalUrl`, `shortLink`, `expirationDate`.
- Failure: `UrlErrorResponseDto` with `status`, `error`.

### Redirect
- `GET /{shortLink}`
- Redirects to original URL if found and not expired.
- Expired links are deleted and return an error payload.

## Core Logic
- Hashing: Guava Murmur3_32 over `url + timestamp` to build short codes.
- Persistence: JPA entity `Url` with `originalUrl`, `shortLink`, `creationDate`, `expirationDate`.
- Expiration: defaults to creation + 60 seconds if not provided; expired links are removed on access.

## Build & Test
- Build: `./mvnw clean package`
- Tests (if/when added): `./mvnw test`

## Notes & Next Steps
- Guava 20.0 and Commons Lang3 3.0 are dated; consider upgrading.
- H2 in-memory is for dev/demo; switch to a persistent DB (Postgres/MySQL) for production.
- Add URL validation, auth/rate-limiting, and analytics if needed.
