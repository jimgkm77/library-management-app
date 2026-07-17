package com.dgiakeimis.library_management_app;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public class Loan {

    public static final String STATUS_ACTIVE = "Ενεργός";
    public static final String STATUS_COMPLETED = "Ολοκληρωμένος";
    public static final String STATUS_OVERDUE = "Καθυστερημένος";

    // Counter used to generate a unique ID for each loan
    private static int loanCounter = 1;

    // Stores the unique identifier of the loan
    private int loanId;

    // Stores the student associated with the loan
    private Student student;

    // Stores the book associated with the loan
    private Book book;

    // Stores the date when the loan was created
    private LocalDate loanDate;

    // Stores the due date of the loan
    private LocalDate dueDate;

    // Stores the date when the book was returned
    private LocalDate returnDate;

    // Creates a new loan and initializes its student, book, dates, and status
    public Loan(Student student, Book book) { 
        this.loanId = loanCounter++;
        this.setStudent(student);
        this.setBook(book);
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(14);
        book.setAvailable(false);
    }

    // Processes the return of a book and updates the loan status and book availability
    public void returnBook(LocalDate returnDate) {
        Objects.requireNonNull(returnDate, "Return date is required");
        if (isReturned()) {
            throw new IllegalStateException("This loan has already been returned");
        }
        if (returnDate.isBefore(loanDate)) {
            throw new IllegalArgumentException("Return date cannot be before loan date");
        }

        this.returnDate = returnDate;
        book.setAvailable(true);
    }

    // Calculates and returns the number of overdue days
    public int getOverdueDays() {
        LocalDate comparisonDate = returnDate == null ? LocalDate.now() : returnDate;
        if (comparisonDate.isAfter(dueDate)) {
            return Math.toIntExact(ChronoUnit.DAYS.between(dueDate, comparisonDate));
        }
        return 0;
    }

    // Returns whether the borrowed book has been returned
    public boolean isReturned() {
        return returnDate != null;
    }

    // Returns the unique identifier of the loan
    public int getLoanId() {
        return loanId;
    }

    // Returns the date when the loan was created
    public LocalDate getLoanDate() {
        return loanDate;
    }

    // Returns the due date of the loan
    public LocalDate getDueDate() {
        return dueDate;
    }

    // Returns the date when the book was returned
    public LocalDate getReturnDate() {
        return returnDate;
    }

    // Returns the full name of the student associated with the loan
    public String getStudentName() {
        return student.getFullName();
    }

    // Returns the title of the borrowed book
    public String getBookTitle() {
        return book.getTitle();
    }

    // Returns the student associated with the loan
    public Student getStudent() {
        return student; 
    }

    // Returns the book associated with the loan
    public Book getBook() {
        return book; 
    }

    // Returns whether the loan is overdue
    public boolean isOverdue() {
        return getOverdueDays() > 0;
    }

    // Returns the current status of the loan
    public String getStatus() {
        if (!isReturned()) {
            return isOverdue() ? STATUS_OVERDUE : STATUS_ACTIVE;
        }
        return isOverdue() ? STATUS_OVERDUE : STATUS_COMPLETED;
    }

    // Updates the student associated with the loan and the stored student name
    public void setStudent(Student student) {
        this.student = Objects.requireNonNull(student, "Student is required");
    }

    // Updates the book associated with the loan and the stored book title
    public void setBook(Book book) {
        this.book = Objects.requireNonNull(book, "Book is required");
    }

    // Updates the loan creation date
    public void setLoanDate(LocalDate loanDate) {
        Objects.requireNonNull(loanDate, "Loan date is required");
        if (dueDate != null && loanDate.isAfter(dueDate)) {
            throw new IllegalArgumentException("Loan date cannot be after due date");
        }
        this.loanDate = loanDate;
    }

    // Updates the due date of the loan
    public void setDueDate(LocalDate dueDate) {
        Objects.requireNonNull(dueDate, "Due date is required");
        if (loanDate != null && dueDate.isBefore(loanDate)) {
            throw new IllegalArgumentException("Due date cannot be before loan date");
        }
        this.dueDate = dueDate;
    }

    // Returns a readable description of the loan
    @Override
    public String toString() {
        return "Loan #" + loanId + ": " + book.getTitle() + " to " + student.getFullName()
                + " (Status: " + getStatus() + ")";
    }
}
