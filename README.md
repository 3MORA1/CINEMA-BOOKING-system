# Cinema Booking System

A Java and PostgreSQL persistence project modeling a cinema booking domain, covering relational database design, entity-relationship modeling, and JPA/Hibernate entity classes.

## Domain & Architecture Overview

The project models a cinema ticket-booking workflow across core domain entities:

- **Core Entities:** `Customer`, `Movie`, `Hall`, `Screening`, and `Ticket`, implemented as Java classes under `cinema/src/main/java/com/mycompany/cinema/` alongside `Cinema.java`.
- **Relational Schema & ERD:** Table definitions, keys, and relationships are captured in `cinema/schema.sql` and illustrated visually in `cinema/Screenshot 2026-12-12 180250.png`.
- **Build & Dependencies:** Managed via Maven (`cinema/pom.xml`) with Hibernate, PostgreSQL, and JPA dependencies.

## Security & Repository Hygiene

- **No Hardcoded Secrets:** Local database credentials and `persistence.xml` are intentionally excluded from the repository to protect sensitive connection details.
- **Clean Build State:** Compiled build outputs (`target/`) are omitted so reviewers can focus on source code, schema design, and project structure.

## Running Locally

1. Create a PostgreSQL database and execute `cinema/schema.sql` to create the tables and constraints.
2. Add your local database connection configuration (`persistence.xml` or environment variables) on your machine without committing secrets.
3. Build and run the project with Maven using `Cinema.java` as the entry point.
