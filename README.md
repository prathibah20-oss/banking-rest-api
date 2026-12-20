# Banking Account & Transaction Management REST API

A backend RESTful web service built with **Java 21**, **Spring Boot**, **Spring Data JPA**, and **H2 Database** to manage bank accounts and execute atomic fund transfers.

## Tech Stack
- **Language:** Java 21
- **Framework:** Spring Boot (Spring Web, Spring Data JPA)
- **Database:** H2 In-Memory Database
- **Build Tool:** Maven

## API Endpoints
- `POST /api/accounts` — Create a new bank account with an initial balance
- `GET /api/accounts` — Retrieve all accounts
- `GET /api/accounts/{id}` — Retrieve account details by ID
- `POST /api/accounts/transfer` — Transfer funds atomically between two accounts (`@Transactional`) with balance validation
