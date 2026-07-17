package com.dgiakeimis.library_management_app;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public class User {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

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
        this.firstName = requireNonBlank(firstName, "First name");
    }

    // Updates the user's last name
    public void setLastName(String lastName) {
        this.lastName = requireNonBlank(lastName, "Last name");
    }

    // Updates the user's birth date
    public void setBirthDate(String birthDate) {
        String normalizedDate = requireNonBlank(birthDate, "Birth date");
        try {
            LocalDate parsedDate = LocalDate.parse(normalizedDate);
            if (parsedDate.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Birth date cannot be in the future");
            }
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("Birth date must use YYYY-MM-DD format", exception);
        }
        this.birthDate = normalizedDate;
    }

    // Updates the user's phone number
    public void setPhone(String phone) {
        this.phone = requireNonBlank(phone, "Phone");
    }

    // Updates the user's email address
    public void setEmail(String email) {
        String normalizedEmail = requireNonBlank(email, "Email");
        if (!EMAIL_PATTERN.matcher(normalizedEmail).matches()) {
            throw new IllegalArgumentException("Email is invalid");
        }
        this.email = normalizedEmail;
    }

    // Returns the user's full name by combining the first and last name
    public String getFullName() {
        return firstName + " " + lastName;
    }

    protected static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " is required");
        }
        return value.trim();
    }
}
