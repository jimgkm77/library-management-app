package com.dgiakeimis.library_management_app;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Year;

import org.junit.jupiter.api.Test;

class ModelValidationTest {

    @Test
    void bookRejectsBlankRequiredFieldsAndFuturePublicationYear() {
        assertThrows(IllegalArgumentException.class,
                () -> new Book(" ", "Title", "Author", "Publisher", 2020, "Category", true));

        assertThrows(IllegalArgumentException.class,
                () -> new Book("ISBN", "Title", "Author", "Publisher",
                        Year.now().getValue() + 1, "Category", true));
    }

    @Test
    void studentRejectsInvalidEmailBirthDateAndMaximumBooks() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("Test", "Student", "2000-01-01", "6900000000",
                        "invalid-email", "S100", "Computer Science"));

        assertThrows(IllegalArgumentException.class,
                () -> new Student("Test", "Student", "01/01/2000", "6900000000",
                        "student@example.com", "S100", "Computer Science"));

        Student student = new Student("Test", "Student", "2000-01-01", "6900000000",
                "student@example.com", "S100", "Computer Science");
        assertThrows(IllegalArgumentException.class, () -> student.setMaxBooks(0));
    }
}
