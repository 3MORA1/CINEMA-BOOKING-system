# Cinema Booking System

A Java and PostgreSQL persistence project modeling a cinema booking domain, covering database schema design, entity-relationship modeling, and JPA/Hibernate entity classes.

## Architectural & Design Highlights

- **Domain Modeling:** Core entities represent real-world cinema operations (`Customer`, `Movie`, `Hall`, `Screening`, and `Ticket`)[span_2](start_span)[span_2](end_span)[span_3](start_span)[span_3](end_span).
- **Relational Integrity:** Structured around relational entities and foreign-key relationships captured in `schema.sql` and visualized in the ERD[span_4](start_span)[span_4](end_span)[span_5](start_span)[span_5](end_span)[span_6](start_span)[span_6](end_span).
- **Security & Repository Hygiene:** Sensitive local database credentials and `persistence.xml` are intentionally excluded from version control, along with build artifacts (`target/`), keeping the repository clean and safe to inspect[span_7](start_span)[span_7](end_span)[span_8](start_span)[span_8](end_span).

## Repository Structure

- `cinema/pom.xml` — Maven project configuration and dependencies (Hibernate, PostgreSQL, JPA)[span_9](start_span)[span_9](end_span)[span_10](start_span)[span_10](end_span)[span_11](start_span)[span_11](end_span).
- `cinema/schema.sql` — PostgreSQL database schema definition[span_12](start_span)[span_12](end_span)[span_13](start_span)[span_13](end_span).
- `cinema/Screenshot 2026-12-12 180250.png` — Entity-Relationship Diagram (ERD) snapshot[span_14](start_span)[span_14](end_span).
- `cinema/src/main/java/com/mycompany/cinema/` — Java source classes (`Cinema.java`, `Customer.java`, `Hall.java`, `Movie.java`, `Screening.java`, `Ticket.java`)[span_15](start_span)[span_15](end_span).

## Local Setup

1. Create a PostgreSQL database and run `cinema/schema.sql` to initialize the tables and constraints[span_16](start_span)[span_16](end_span)[span_17](start_span)[span_17](end_span).
2. Configure your local JPA/database connection settings (`persistence.xml` or environment variables) on your machine without committing credentials.
3. Build and run the project via Maven (`Cinema.java` as main entry point)[span_18](start_span)[span_18](end_span)[span_19](start_span)[span_19](end_span).
