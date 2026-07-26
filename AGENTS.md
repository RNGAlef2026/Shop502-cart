# AGENTS.md

## Project

Shop502-cart

Proof of Concept (POC) of a Text User Interface (TUI) for managing an anonymous user's shopping cart.

## Technologies

- Java 21
- Maven
- JUnit 5
- JaCoCo
- GitHub Actions

## Project Structure

```
src/
 ├── main/
 │    └── java/com/shop502
 │         ├── model
 │         ├── service
 │         ├── ui
 │         └── Main.java
 └── test/
      └── java/com/shop502
```

## Build

```bash
mvn clean package
```

## Run Tests

```bash
mvn test
```

## Run Application

```bash
mvn exec:java
```

## Coding Guidelines

- Follow TDD when adding features.
- Keep business logic inside CartService.
- Write unit tests for new functionality.
- Use GitHub Flow.