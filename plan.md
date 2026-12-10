# Banking application implementation plan

This is a provisional learning plan based on the repository. The [shared project flow](https://chatgpt.com/share/6b0e9178-2304-83ec-aceb-1ba984718da8) returned a preview without the transcript. Check the milestones against the transcript once it is available.

Work through one milestone at a time. For each milestone, explain the concept, try a small exercise, and verify the result. The learner writes the implementation and can ask for hints, review, or explicitly authorize code changes.

## Starting point

- The Java 17 Spring Boot application has JPA mappings for `Users`, `Account`, and `AuditLog`.
- `Transaction`, `LedgerEntry`, and `IdempotencyRecord` are empty placeholders.
- The project has a Spring context smoke test. The checked-in Maven build and application configuration provide no database driver or datasource.
- Repositories, services, controllers, authentication, and transfer processing are pending.

## Milestones

| Milestone | What to build and learn | How to verify |
| --- | --- | --- |
| 1. Database and JPA | Choose the database from the project flow, configure its JDBC driver and datasource, then inspect how the existing entities map to tables and constraints. | Run the Spring context test and inspect the resulting schema. Explain the effect of the unique `Account.userId` column and how it differs from the `AuditLog.actor` relationship. |
| 2. User registration and authentication | Learn the controller, service, and repository roles through registration. Validate request DTOs, hash passwords before saving, and wire login and authorization according to the project flow. | Register a user, check duplicate email handling, verify that responses omit password data, and check that protected operations require authentication. |
| 3. Account creation and lookup | Implement account creation and lookup through a service. Confirm ownership, account cardinality, initial balance, and status rules against the project flow. | Create and retrieve an account. Test the ownership and uniqueness rules. |
| 4. Transfer and ledger | Model one transfer and its debit and credit ledger entries. Validate the amount, ownership, account status, and available funds. Commit balance changes and ledger entries in one database transaction. | Transfer a sample amount and reconcile both balances with the ledger. Verify that a failure during processing rolls back the balance and ledger changes. |
| 5. Retries and concurrency | Learn how idempotency keys identify retries and how database locking coordinates simultaneous transfers. Define what happens when a key is reused with different input. | Repeat the same request and verify that money moves once. Send concurrent requests and verify that the source account cannot overspend. |
| 6. Audit and end-to-end checks | Record actor, action, target, and time at the points required by the project flow. Decide how to persist audit events for failures that roll back a transfer. | Trace a successful transfer and a rejected attempt. Check that audit events and ledger entries each answer their intended questions. |

## First exercise

Open `Account.java` and `AuditLog.java`. Predict which table enforces one account per user ID and which table has a foreign key to the user table. Identify the annotation responsible for each. Then open `pom.xml` and `application.properties` and identify what Spring still needs to connect to a database.

Once the database choice is confirmed, add its JDBC dependency and local connection settings. Run `./mvnw test` on macOS or Linux, or `.\mvnw.cmd test` in PowerShell. Compare the schema with your predictions before starting registration.
