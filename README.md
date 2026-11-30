# ERP System

A multi-company ERP backend with a simple web interface, built with Spring Boot.

## Features
- JWT login with BCrypt-hashed passwords
- Company → Depot → Financial Year scoping: each user is assigned the combinations they may work in and picks one after login
- Admin pages for creating users (with mandatory access assignment), companies and depots
- Sidebar menu built from the database `modules` table, so new modules need no code change
- Role / module / permission data model (enforcement is on the roadmap)

## Tech stack
Java 21, Spring Boot 3.5, Spring Security, JWT (jjwt), Spring Data JPA / Hibernate, MySQL 8, plain HTML/CSS/JavaScript served from Spring's static folder.

## Run locally
1. Install JDK 21 and MySQL 8, then create the database: `CREATE DATABASE business_erp;`
2. Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties` and fill in your MySQL username and password and a long random `jwt.secret`.
3. Start the app: `mvnw.cmd spring-boot:run` (Windows) or `./mvnw spring-boot:run`
4. Open http://localhost:8080

Tables are created automatically on first start.

## Roadmap
- First-run seeding of an admin user and default role
- Enforce role-based permissions on endpoints and menu items
- Edit and delete on the master pages
- Accounting Year, Role and other master pages
- Automated tests