package com.dgiakeimis.library_management_app;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {

    // Counter used to generate a unique ID for each loan
    private static int loanCounter = 1;

    // Stores the unique identifier of the loan
    private int loanId;

    // Stores the student associated with the loan
    private Student student;

    // Stores the full name of the student
    private String studentName;

    // Stores the book associated with the loan
    private Book book;

    // Stores the title of the borrowed book
    private String bookTitle;

    // Stores the date when the loan was created
    private LocalDate loanDate;

    // Stores the due date of the loan
    private LocalDate dueDate;

    // Stores the date when the book was returned
    private LocalDate returnDate;

    // Indicates whether the loan is overdue
    private boolean isOverdue;

    // Stores the current status of the loan
    private String status;

    // Creates a new loan and initializes its student, book, dates, and status
    public Loan(Student student, Book book) { 
        this.loanId = loanCounter++;
        this.setStudent(student);
        this.setBook(book);
        this.studentName = student.getFullName();
        this.bookTitle = book.getTitle();
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(14);
        this.setStatus("Ενεργός");
        this.setOverdue(false);
        book.setAvailable(false);
    }

    // Processes the return of a book and updates the loan status and book availability
    public void returnBook(LocalDate returnDate) {
        this.returnDate = returnDate;
        if (returnDate.isAfter(dueDate)) {
            this.isOverdue = true;
            this.status = "Καθυστερημένος";
        } else {
            this.status = "Ολοκληρωμένος";
        }
        book.setAvailable(true);
    }

    // Calculates and returns the number of overdue days
    public int getOverdueDays() {
        if (returnDate != null && returnDate.isAfter(dueDate)) {
            return (int) ChronoUnit.DAYS.between(dueDate, returnDate);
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
        return studentName;
    }

    // Returns the title of the borrowed book
    public String getBookTitle() {
        return bookTitle;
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
        return isOverdue;
    }

    // Returns the current status of the loan
    public String getStatus() {
        return status; 
    }

    // Updates the student associated with the loan and the stored student name
    public void setStudent(Student student) {
        this.student = student;
        this.studentName = student.getFullName();
    }

    // Updates the book associated with the loan and the stored book title
    public void setBook(Book book) {
        this.book = book;
        this.bookTitle = book.getTitle();
    }

    // Updates the loan creation date
    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    // Updates the due date of the loan
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    // Updates the date when the book was returned
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    // Updates the current status of the loan
    public void setStatus(String status) {
        this.status = status;
    }

    // Updates whether the loan is overdue
    public void setOverdue(boolean isOverdue) {
        this.isOverdue = isOverdue;
    }

    // Returns a readable description of the loan
    @Override
    public String toString() {
        return "Loan #" + loanId + ": " + book.getTitle() + " to " + student.getFullName()
                + " (Status: " + status + ")";
    }
}