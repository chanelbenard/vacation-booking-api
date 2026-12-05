# Vacation Booking API

## Overview

A Java-based backend application designed to process vacation reservations and customer purchases through RESTful web services. The application manages customer records, vacation packages, excursions, shopping carts, and order transactions using a MySQL relational database.

## Technologies

- Java 17
- Spring Boot 3.3.6
- Spring Data JPA
- Spring Data REST
- Hibernate
- MySQL
- Maven
- Lombok
- Jakarta Bean Validation

## Key Features

- RESTful checkout endpoint
- Vacation and excursion management
- Relational database entity mapping
- Transactional purchase processing
- Server-side price calculations using BigDecimal
- UUID-based order tracking
- Shopping cart and customer management

## Application Architecture

The application follows a layered architecture consisting of:

- Controller: Handles incoming HTTP requests.
- Service: Processes business logic and checkout transactions.
- Repository: Manages database access.
- Entity: Represents relational database objects.

## API Endpoint

POST /api/checkout/purchase

Processes a purchase request and returns a unique order tracking number.

## Getting Started

### Prerequisites

- Java 17
- MySQL
- Maven or the included Maven Wrapper
- A compatible database schema

### Running the Application

Configure the MySQL connection using environment variables before starting the application.

Windows:

`.\mvnw.cmd spring-boot:run`

Linux/macOS:

`./mvnw spring-boot:run`

## Testing and Technical Improvements

- Externalized database credentials using environment variables.
- Configured a local MySQL development environment.
- Implemented database access controls following the principle of least privilege.
- Configured Hibernate schema validation.
- Verified REST API customer retrieval using sample data.
- Implemented an automated checkout unit test using JUnit 5 and Mockito to validate vacation and excursion price calculations.

### Running the Checkout Unit Test

Windows:

`.\mvnw.cmd "-Dtest=CheckoutServiceImplTest" test`

The checkout unit test uses mocked repositories and does not require a running MySQL server.

## Planned Improvements

- Automated unit and integration testing
- Improved request validation
- Centralized exception handling
- OpenAPI documentation
- Continuous integration using GitHub Actions


## Project Background

Originally developed as part of my Bachelor of Science in Computer Science coursework at Western Governors University. This private repository documents my academic development experience and ongoing technical improvements.

University-provided materials remain subject to applicable academic and intellectual property restrictions.