# Spring Boot 3 JDBC Product Repository

A backend implementation using **Spring Boot 3.4.3** and **Java 21** to manage a product database using Spring JDBC.

## Project Evolution
This project tracks the learning journey of implementing a Repository pattern. A key challenge solved was navigating the **Jakarta EE 10** transition, specifically correctly mapping the `DataSource` imports within a Spring Boot 3 environment.

## Tech Stack
* **Language:** Java 21
* **Framework:** Spring Boot 3.4.3
* **Database:** MySQL
* **Build Tool:** Maven

## Getting Started
1. Clone the repository.
2. Navigate to `src/main/resources/`.
3. Rename `application.properties.example` to `application.properties`.
4. Update the database URL, username, and password with your local MySQL credentials.
5. Build and run:
   ```bash
   ./mvnw.cmd spring-boot:run