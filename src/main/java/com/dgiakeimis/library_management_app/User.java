package com.dgiakeimis.library_management_app;

public class User {

    // Counter used to automatically assign a unique ID to each user
    private static int idCounter = 1;

    // Basic information stored for each user
    private int id;
    private String firstName;
    private String lastName;
    private String birthDate;
    private String phone;
    private String email;

    // Creates a new user, assigns a unique ID, and initializes the user's information
    public User(String firstName, String lastName, String birthDate, String phone, String email) {
        this.id = idCounter++;
        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.setBirthDate(birthDate);
        this.setPhone(phone);
        this.setEmail(email);
    }

    // GETTERS

    // Returns the unique ID of the user
    public int getId() {
        return id;
    }

    // Returns the user's first name
    public String getFirstName() {
        return firstName;
    }

    // Returns the user's last name
    public String getLastName() {
        return lastName;
    }

    // Returns the user's birth date
    public String getBirthDate() {
        return birthDate;
    }

    // Returns the user's phone number
    public String getPhone() {
        return phone;
    }

    // Returns the user's email address
    public String getEmail() {
        return email;
    }

    // SETTERS

    // Updates the user's first name
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Updates the user's last name
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Updates the user's birth date
    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    // Updates the user's phone number
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Updates the user's email address
    public void setEmail(String email) {
        this.email = email;
    }

    // Returns the user's full name by combining the first and last name
    public String getFullName() {
        return firstName + " " + lastName;
    }
}