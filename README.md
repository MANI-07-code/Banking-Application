# Banking Application

A Java 17 and Spring Boot backend in development. The current implementation defines the JPA models for users, bank accounts, and audit events.

## Data model

| Class | Current implementation |
| --- | --- |
| `Users` | Stores a generated UUID, full name, email, and password field. Email is required, validated for format, and constrained to be unique. |
| `Account` | Stores a generated UUID, user UUID, unique account number, `BigDecimal` balance with two decimal places, account type, and status. The unique user UUID limits each user ID to one account. The field is stored as a UUID column and has no JPA relationship to `Users`. |
| `AuditLog` | Stores a generated UUID, the user who performed the action, the action type, the affected entity type and ID, and a timestamp set when the record is first persisted. The actor is mapped as a many-to-one relationship to `Users`. |

Account types are `SAVINGS` and `CURRENT`. Account statuses are `ACTIVE` and `DEACTIVE`. The audit action enum covers user changes, login and logout, account changes, transfer outcomes, and unauthorized access attempts.

## Project layout

| Path | Purpose |
| --- | --- |
| `src/main/java/com/mani/bankingapplication/BankingApplication.java` | Spring Boot entry point |
| `src/main/java/com/mani/bankingapplication/entity/` | JPA entities and placeholder classes |
| `src/main/java/com/mani/bankingapplication/enums/` | Account types, statuses, and audit actions |
| `src/main/resources/application.properties` | Application configuration |
| `src/test/java/` | Spring context smoke test |
| `pom.xml` | Maven build and dependencies for Spring MVC, Spring Data JPA, validation, and Lombok |

## Current scope

`Transaction`, `LedgerEntry`, and `IdempotencyRecord` are empty placeholders for transfer records, ledger movements, and duplicate request handling. Repositories, services, REST controllers, authentication, password hashing, and transfer processing are still pending.

## Local setup

The repository includes a Maven Wrapper. Use JDK 17 and add a JDBC driver and matching datasource configuration before starting the application or running its Spring context test. The checked-in configuration currently sets only the application name.

Once the datasource is configured, run the following commands from the project root in PowerShell.

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

On macOS or Linux, use `./mvnw` with the same Maven goals.
