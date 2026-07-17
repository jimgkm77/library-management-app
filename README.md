# Library Management System

[![Build](https://github.com/jimgkm77/library-management-app/actions/workflows/build.yml/badge.svg)](https://github.com/jimgkm77/library-management-app/actions/workflows/build.yml)

A JavaFX desktop application for managing books, students, loans, and fines. The project was originally developed as a university assignment and has been refined as a portfolio project to demonstrate object-oriented design, JavaFX event handling, business-rule validation, Maven builds, and automated testing.

The user interface is currently available in Greek.

## Features

- Add, edit, and delete books
- Add and edit student information
- Validate required fields, dates, email addresses, publication years, and borrowing limits
- Prevent duplicate ISBN and student registration numbers
- Search students by name, student ID, or department
- Search available books by title, author, ISBN, or category
- Create book loans and enforce each student's borrowing limit
- Automatically update book availability on loan and return
- Detect active overdue loans after their due date
- Track active, completed, and overdue loans
- Calculate capped fines for returned overdue books
- Prevent duplicate fines for the same loan
- Track pending and paid fines
- Protect books that are referenced by loan history from deletion

## Technologies

- Java 17
- JavaFX 21
- Maven
- JUnit 5
- GitHub Actions

## Application Rules

- A standard loan lasts 14 days.
- A student cannot exceed their configured maximum number of active loans.
- A borrowed book is automatically marked unavailable and becomes available again when returned.
- A loan becomes overdue when its due date passes, even before the book is returned.
- Overdue fines are calculated at €1 per day, up to a maximum of €10.
- Only one fine can be created for each loan.

## Project Structure

```text
src/
├── main/java/com/dgiakeimis/library_management_app/
│   ├── App.java
│   ├── Book.java
│   ├── Student.java
│   ├── Loan.java
│   ├── Fine.java
│   └── *SceneCreator.java
└── test/java/com/dgiakeimis/library_management_app/
    ├── LoanTest.java
    ├── FineTest.java
    └── ModelValidationTest.java
```

Application data is stored in memory and resets when the application closes. Sample books and students are loaded at startup so the main workflows can be evaluated immediately.

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer

No separate JavaFX SDK installation is required because Maven downloads the JavaFX dependencies.

## Run Locally

```bash
git clone https://github.com/jimgkm77/library-management-app.git
cd library-management-app
mvn clean javafx:run
```

## Run the Tests

```bash
mvn clean test
```

The repository also runs `mvn clean verify` automatically through GitHub Actions on every push and pull request.

## Screenshots

### Main Menu

<img src="screenshots/main-menu.png" alt="Library Management System main menu" width="700">

### Book Management

<img src="screenshots/book-management.png" alt="Book management interface" width="900">

### Student Management

<img src="screenshots/student-management.png" alt="Student management interface" width="900">

### Loan Management

<img src="screenshots/loan-management.png" alt="Loan management interface" width="900">

### Fine Management

<img src="screenshots/fine-management.png" alt="Fine management interface" width="800">

## Future Improvements

- Persistent storage with a relational database
- Authentication and librarian roles
- Additional JavaFX styling and responsive layouts

## Author

Dimitrios Giakeimis
