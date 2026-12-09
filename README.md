# memdex

An in-memory betting exchange modeled on the LMAX exchange architecture: a single-threaded
business logic processor fed by an event journal, matching back and lay bets entirely in memory.

## Stack

- Java 25 (Gradle toolchain)
- Spring Boot 4.2.0 (Gradle plugin and BOM)
- Gradle 9.9.3 (Groovy DSL, wrapper included)
- Lombok, Caffeine
- JUnit (Jupiter 6.x, as managed by the Spring Boot BOM)

Library versions are not pinned by hand: they follow the latest releases compatible with
Java 25 and are managed by the Spring Boot BOM.

## Layout

| Package | Purpose |
|---|---|
| `com.carlos.memdex.engine` | Single-threaded business logic processor |
| `com.carlos.memdex.matching` | Order books and matching |
| `com.carlos.memdex.model` | Domain model |
| `com.carlos.memdex.journal` | Event journal and replay |

## Build

```bash
./gradlew build
```

## Postgres

`compose.yaml` runs the official `postgres` image (dev-only credentials `memdex`/`memdex`/`memdex`)
with a named volume and a `pg_isready` healthcheck.

- `./gradlew bootRun` starts it automatically through Spring Boot's Docker Compose support.
- Manually: `docker compose up -d` / `docker compose down`.
- **Docker must be running for `./gradlew build`**: the integration test starts its own
  Postgres with Testcontainers (`@ServiceConnection`); Docker Compose support is disabled in tests.
