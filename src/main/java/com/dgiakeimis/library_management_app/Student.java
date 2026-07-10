package com.dgiakeimis.library_management_app;

public class Student extends User {

    // Stores the unique registration number of the student
    private String studentId;

    // Stores the academic department of the student
    private String department;

    // Defines the maximum number of books the student can borrow
    private int maxBooks = 5;

    // Creates a new student and initializes all inherited and student-specific properties
    public Student(String firstName, String lastName, String birthDate, String phone, String email,
                   String studentId, String department) {
        super(firstName, lastName, birthDate, phone, email);
        this.studentId = studentId;
        this.department = department;
    }

    // Returns the unique registration number of the student
    public String getStudentId() {
        return studentId;
    }

    // Returns the academic department of the student
    public String getDepartment() {
        return department;
    }

    // Returns the maximum number of books the student can borrow
    public int getMaxBooks() {
        return maxBooks;
    }

    // Updates the registration number of the student
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // Updates the academic department of the student
    public void setDepartment(String department) {
        this.department = department;
    }

    // Updates the maximum number of books the student can borrow
    public void setMaxBooks(int maxBooks) {
        this.maxBooks = maxBooks;
    }

    // Returns the full name of the student inherited from the User class
    public String getFullName() {
        return super.getFullName();
    }
}