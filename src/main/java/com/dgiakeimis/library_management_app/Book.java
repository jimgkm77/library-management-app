package com.dgiakeimis.library_management_app;

import java.time.Year;

public class Book {

    // Stores the main information and availability status of a book
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private int year;
    private String category;
    private boolean available;

    // Creates a new book and initializes all its properties
    public Book(String isbn, String title, String author, String publisher, int year, String category, boolean available) {
        this.setIsbn(isbn);
        this.setTitle(title);
        this.setAuthor(author);
        this.setPublisher(publisher);
        this.setYear(year);
        this.setCategory(category);
        this.setAvailable(available);
    }

    // Returns the ISBN of the book
    public String getIsbn() {
        return isbn;
    }

    // Returns the title of the book
    public String getTitle() {
        return title;
    }

    // Returns the author of the book
    public String getAuthor() {
        return author;
    }

    // Returns the publisher of the book
    public String getPublisher() {
        return publisher;
    }

    // Returns the publication year of the book
    public int getYear() {
        return year;
    }

    // Returns the category of the book
    public String getCategory() {
        return category;
    }

    // Returns whether the book is currently available for borrowing
    public boolean isAvailable() {
        return available;
    }

    // Updates the ISBN of the book
    public void setIsbn(String isbn) {
        this.isbn = requireNonBlank(isbn, "ISBN");
    }

    // Updates the title of the book
    public void setTitle(String title) {
        this.title = requireNonBlank(title, "Title");
    }

    // Updates the author of the book
    public void setAuthor(String author) {
        this.author = requireNonBlank(author, "Author");
    }

    // Updates the publisher of the book
    public void setPublisher(String publisher) {
        this.publisher = requireNonBlank(publisher, "Publisher");
    }

    // Updates the publication year of the book
    public void setYear(int year) {
        if (year < 1450 || year > Year.now().getValue()) {
            throw new IllegalArgumentException("Publication year is invalid");
        }
        this.year = year;
    }

    // Updates the category of the book
    public void setCategory(String category) {
        this.category = requireNonBlank(category, "Category");
    }

    // Updates the availability status of the book
    public void setAvailable(boolean available) {
        this.available = available;
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " is required");
        }
        return value.trim();
    }
}
