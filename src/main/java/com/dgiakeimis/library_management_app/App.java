package com.dgiakeimis.library_management_app;

import javafx.application.Application;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

// Main application class responsible for starting the JavaFX application
public class App extends Application {

    // Stores the primary stage so it can be accessed by the different scenes
    private static Stage primaryStage;

    // Initializes and displays the main application window
    @Override
    public void start(Stage stage) {
        DataStore.initializeData();

        primaryStage = stage;

        SceneCreator mainScene = new MainSceneCreator(400, 300);
        stage.setScene(mainScene.createScene());
        stage.setTitle("Σύστημα Διαχείρισης Βιβλιοθήκης");
        stage.show();
    }

    // Returns the primary stage of the application
    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    // Main entry point of the application
    public static void main(String[] args) {
        launch(args);
    }

    // Stores and manages the application data in memory during runtime
    public static class DataStore {

        // Lists used to store books, students, loans, and fines
        private static final List<Book> books = new ArrayList<>();
        private static final List<Student> students = new ArrayList<>();
        private static final List<Loan> loans = new ArrayList<>();
        private static final List<Fine> fines = new ArrayList<>();

        // Returns the list of books
        public static List<Book> getBooks() {
            return books;
        }

        // Adds a new book to the data store
        public static void addBook(Book book) {
            books.add(book);
        }

        // Removes a book from the data store
        public static void removeBook(Book book) {
            books.remove(book);
        }

        // Returns the list of students
        public static List<Student> getStudents() {
            return students;
        }

        // Adds a new student to the data store
        public static void addStudent(Student student) {
            students.add(student);
        }

        // Removes a student from the data store
        public static void removeStudent(Student student) {
            students.remove(student);
        }

        // Returns the list of loans
        public static List<Loan> getLoans() {
            return loans;
        }

        // Adds a new loan to the data store
        public static void addLoan(Loan loan) {
            loans.add(loan);
        }

        // Removes a loan from the data store
        public static void removeLoan(Loan loan) {
            loans.remove(loan);
        }

        // Returns the list of fines
        public static List<Fine> getFines() {
            return fines;
        }

        // Adds a new fine to the data store
        public static void addFine(Fine fine) {
            fines.add(fine);
        }

        // Updates an existing fine based on its unique ID
        public static void updateFine(Fine fine) {
            for (int i = 0; i < fines.size(); i++) {
                if (fines.get(i).getFineId() == fine.getFineId()) {
                    fines.set(i, fine);
                    break;
                }
            }
        }

        // Initializes the application with sample students and books
        public static void initializeData() {

            // Prevents sample data from being added more than once
            if (!students.isEmpty() || !books.isEmpty()) {
                return;
            }

            // Adds sample students
            students.add(new Student("Γιάννης", "Παπαδόπουλος", "2000-05-10", "6944123456", "giannis@example.com", "S001", "Πληροφορική"));
            students.add(new Student("Μαρία", "Καραγιάννη", "1999-07-15", "6987654321", "maria@example.com", "S002", "Μηχανολογία"));
            students.add(new Student("Κώστας", "Νικολάου", "2001-03-22", "6977123456", "kostas@example.com", "S003", "Οικονομικά"));
            students.add(new Student("Ελένη", "Δημητρίου", "2002-09-30", "6955123456", "eleni@example.com", "S004", "Νομική"));
            students.add(new Student("Πέτρος", "Αναστασίου", "2000-12-18", "6933123456", "petros@example.com", "S005", "Ιατρική"));

            // Adds sample books
            books.add(new Book("978-960-453-709-4", "Ο Κόσμος", "Ιούλιος Βερν", "Παπαδόπουλος", 2010, "Λογοτεχνία", true));
            books.add(new Book("978-960-03-2324-5", "Η Τέχνη", "Πικάσο", "Καστανιώτης", 2005, "Τέχνη", true));
            books.add(new Book("978-618-5040-24-0", "Αλγόριθμοι", "Αντουάν ντε Σαιντ-Εξυπερύ", "Εστία", 2015, "Μαθηματικά", true));
            books.add(new Book("978-960-16-2038-3", "Εισαγωγή στην Πληροφορική", "Σαράκης", "Κριτική", 2018, "Τεχνολογία", true));
            books.add(new Book("978-960-7265-92-9", "Δομές Δεδομένων", "Robert", "Κλειδάριθμος", 2011, "Τεχνολογία", true));
            books.add(new Book("978-960-531-202-2", "Οδύσσεια", "Όμηρος", "Παπάς", 2001, "Λογοτεχνία", true));
            books.add(new Book("978-960-04-4332-4", "Η Εξέλιξη", "Κάρολος", "Σαββίδης", 1997, "Επιστήμη", true));
            books.add(new Book("978-618-03-1518-7", "Ψυχολογία", "Richard", "Gutenberg", 2014, "Ψυχολογία", true));
            books.add(new Book("978-960-209-872-4", "Μαθηματικά Λυκείου", "Α. Παπαδόπουλος", "Σαββάλας", 2007, "Εκπαίδευση", true));
            books.add(new Book("978-960-569-164-8", "Προγραμματισμός σε Java", "Herbert", "Γκιούρδας", 2013, "Τεχνολογία", true));
        }
    }
}