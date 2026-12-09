# memdex

An in-memory betting exchange modeled on the LMAX exchange architecture: a single-threaded
business logic processor fed by an event journal, matching back and lay bets entirely in memory.

## Stack

- Java 25
- Gradle (Groovy DSL, wrapper included)
- Lombok, Caffeine

## Layout

| Package | Purpose |
|---|---|
| `com.memdex.engine` | Single-threaded business logic processor |
| `com.memdex.matching` | Order books and matching |
| `com.memdex.model` | Domain model |
| `com.memdex.journal` | Event journal and replay |

## Build

```bash
./gradlew build
```
