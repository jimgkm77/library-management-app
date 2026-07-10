package com.dgiakeimis.library_management_app;

public class Librarian extends User {

    // Stores the department where the librarian works
    private String department;

    // Stores the librarian's education level
    private String educationLevel;

    // Creates a new librarian and initializes all inherited and specific properties
    public Librarian(String firstName, String lastName, String birthDate, String phone, String email,
                     String department, String educationLevel) {
        super(firstName, lastName, birthDate, phone, email);
        this.setDepartment(department);
        this.setEducationLevel(educationLevel);
    }

    // Returns the department where the librarian works
    public String getDepartment() {
        return department;
    }

    // Returns the librarian's education level
    public String getEducationLevel() {
        return educationLevel;
    }

    // Updates the librarian's department
    public void setDepartment(String department) {
        this.department = department;
    }

    // Updates the librarian's education level
    public void setEducationLevel(String educationLevel) {
        this.educationLevel = educationLevel;
    }

    // Returns the librarian's full name inherited from the User class
    public String getFullName() {
        return super.getFullName();
    }
}