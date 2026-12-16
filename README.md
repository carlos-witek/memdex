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
| `com.carlos.memdex.controllers` | Inbound entry points (HTTP / API layer) |
| `com.carlos.memdex.controllers.apis` | Controller interfaces (validation annotations) |
| `com.carlos.memdex.controllers.requests` | Inbound request payloads (DTOs) |
| `com.carlos.memdex.controllers.responses` | Outbound response payloads (DTOs) |
| `com.carlos.memdex.services` | Business logic and orchestration |
| `com.carlos.memdex.repositories` | Persistence access |
| `com.carlos.memdex.repositories.entities` | Persistent entities mapped by the repositories |

Controller classes carry the Spring controller annotations (`@RestController`, `@RequestMapping`, ...); validation annotations (`@Valid`, `@NotNull`, ...) go on the interfaces in `controllers.apis`.

Services are broken down by domain: small, single-class services live directly in `services`; larger domains get their own sub-package (`services.<domain>`). Services are concrete classes; no interface is created by default (add one only when there is a real need).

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
