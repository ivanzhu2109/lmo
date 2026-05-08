# League Middle Office

Shallow Spring Boot monolith for league operations, season registration, venue bookings, product workflow, evaluation moderation, and audit/export scaffolding.

## Run locally

```bash
mvn -pl league-web -am spring-boot:run
```

## Test

```bash
mvn test
```

## Docker

```bash
docker build -t league-middle-office .
docker run --rm -p 8080:8080 league-middle-office
```

The service exposes a health endpoint at `http://localhost:8080/actuator/health`.
