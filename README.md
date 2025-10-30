Backend README – Library Management System
Overview

This is the Spring Boot backend for the Library Management System. It exposes REST APIs for managing books, including:

CRUD operations (Create, Read, Update, Delete)

Pagination and search

Backend validation for book fields

Prerequisites
Java 17 or higher
Maven 3.8+
IDE IntelliJ
Database: H2 (in-memory)

Setup
1. Clone the repository
   git clone <backend-repo-url>
   cd backend

2. Configure application properties

Update src/main/resources/application.properties:

# Server port
server.port=8085

# H2 Database (example)
spring.datasource.url=jdbc:h2:mem:librarydb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=update

3. Build and Run
   mvn clean install
   mvn spring-boot:run


Backend API will run at http://localhost:8085/api/books

H2 Console (if enabled) at http://localhost:8085/h2-console

API Endpoints
Endpoint	Method	Description
/api/books	GET	Get list of books
/api/books/all	GET	Get all books
/api/books/count	GET	Get total book count
/api/books/search?query=<txt>	GET	Search books by title or author
/api/books/search/count	GET	Get count of search results
/api/books	POST Add a new book
/api/books/{id}	PUT	Update an existing book
/api/books/{id}	DELETE	Delete a book by ID

Notes:
Make sure to start the backend before using the frontend.
Validation errors return JSON with field-specific messages.
You can test endpoints using Postman or curl.