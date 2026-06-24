# Smart Library Management System (Java)

A unique library management system built in Java using Spark Java and Velocity templates. This project focuses on community engagement through clubs, book recommendation logic, and analytics.

## Features

- Book inventory with shelf location and condition notes
- Borrow flow with loan code generation
- Genre-based reading clubs
- Analytics dashboard for library statistics
- REST API endpoint for books

## Run locally

1. Install Java 17 or newer.
2. In the project root, build with Maven:
   ```bash
   mvn package
   ```
3. Run the application:
   ```bash
   mvn exec:java
   ```
4. Open `http://localhost:4567`

## Project structure

- `pom.xml` — Maven project configuration
- `src/main/java/com/library/` — Java source files
- `src/main/resources/templates/` — Velocity templates

## Notes

- The app uses in-memory sample data and does not require a database.
- Modify `LibraryService` to add new books, clubs, or borrowing logic.
