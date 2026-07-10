# Library Management System

A desktop Library Management System developed in Java using JavaFX and Maven.

The application provides a graphical user interface for managing books, students, loans, and fines. It was developed as a university project and demonstrates object-oriented programming principles, JavaFX GUI development, event handling, and application data management.

## Features

- Add, edit, and delete books
- Manage student information
- Search students by name, student ID, or department
- Search available books by title, author, ISBN, or category
- Create and manage book loans
- Limit the maximum number of active loans per student
- Return borrowed books and automatically update book availability
- Track active, completed, and overdue loans
- Calculate fines for overdue books
- Prevent duplicate fines for the same loan
- Manage pending and paid fines
- Filter loans and fines by status

## Technologies Used

- Java
- JavaFX
- Maven
- Object-Oriented Programming (OOP)
- Eclipse IDE

## Project Structure

The application is organized into separate model and user interface classes.

- `App` – Application entry point and in-memory data management
- `User` – Base class for application users
- `Student` – Represents library students
- `Librarian` – Represents library staff members
- `Book` – Represents books and their availability
- `Loan` – Handles book borrowing and returns
- `Fine` – Handles overdue loan fines
- `FeePolicy` – Defines the fine calculation policy
- `SceneCreator` – Base class for JavaFX scenes
- `MainSceneCreator` – Main application navigation
- `BookManagementSceneCreator` – Book management interface
- `StudentManagementSceneCreator` – Student management interface
- `LoanManagementSceneCreator` – Loan management interface
- `FineManagementSceneCreator` – Fine management interface

## Application Logic

The application uses an in-memory data store to manage books, students, loans, and fines during runtime.

When a book is borrowed, its availability status is automatically updated. Students are limited to a configurable maximum number of active loans. When a book is returned after its due date, the loan is marked as overdue and a fine can be calculated according to the application's fine policy.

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

## How to Run

1. Clone the repository.
2. Open the project in an IDE that supports Maven.
3. Make sure Java and JavaFX are properly configured.
4. Install the Maven dependencies.
5. Run the `App` class.

## Future Improvements

- Persistent data storage using a relational database
- Improved input validation
- User authentication and role management
- Enhanced graphical user interface
- Automated testing

## Author

Dimitrios Giakeimis