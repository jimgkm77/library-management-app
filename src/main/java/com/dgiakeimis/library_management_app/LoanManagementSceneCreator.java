package com.dgiakeimis.library_management_app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LoanManagementSceneCreator extends SceneCreator implements EventHandler<MouseEvent> {

    // Table used to display all loans
    private TableView<Loan> loanTable;

    // Observable list used to display and update loan data
    private ObservableList<Loan> loanObservableList;

    // Search fields used to filter students and books
    private TextField searchStudentField, searchBookField;

    // Buttons used for loan operations and navigation
    private Button createLoanBtn, returnLoanBtn, backBtn, calculateFineBtn;

    // Buttons used to filter loans based on their status
    private Button showActiveBtn, showOverdueBtn, showCompletedBtn, showAllBtn;

    // Tables used to display students and available books
    private TableView<Student> studentTable;
    private TableView<Book> bookTable;

    // Observable lists used to display and update student and book data
    private ObservableList<Student> studentObservableList;
    private ObservableList<Book> bookObservableList;

    // Initializes the loan management scene with the specified dimensions
    public LoanManagementSceneCreator(int width, int height) {
        super(width, height);
    }

    // Creates and configures the loan management scene
    @Override
    public Scene createScene() {
        loanTable = new TableView<>();

        // Loads the existing loans from the application data storage
        loanObservableList = FXCollections.observableArrayList(App.DataStore.getLoans());
        loanTable.setItems(loanObservableList);
        createLoanTableColumns();
        loanTable.setPrefHeight(200);

        // Creates the search fields for students and books
        searchStudentField = new TextField();
        searchStudentField.setPromptText("Αναζήτηση Φοιτητή");

        searchBookField = new TextField();
        searchBookField.setPromptText("Αναζήτηση Βιβλίου");

        // Creates the loan management and filtering buttons
        createLoanBtn = new Button("Νέος Δανεισμός");
        returnLoanBtn = new Button("Επιστροφή Βιβλίου");
        calculateFineBtn = new Button("Υπολογισμός Προστίμου");
        showActiveBtn = new Button("Ενεργοί");
        showOverdueBtn = new Button("Καθυστερημένοι");
        showCompletedBtn = new Button("Ολοκληρωμένοι");
        showAllBtn = new Button("Προβολή δανεισμών");
        backBtn = new Button("Πίσω");

        // Connects the buttons to the event handler
        createLoanBtn.setOnMouseClicked(this);
        returnLoanBtn.setOnMouseClicked(this);
        calculateFineBtn.setOnMouseClicked(this);
        showActiveBtn.setOnMouseClicked(this);
        showOverdueBtn.setOnMouseClicked(this);
        showCompletedBtn.setOnMouseClicked(this);
        showAllBtn.setOnMouseClicked(this);
        backBtn.setOnMouseClicked(this);

        // Creates the main layouts of the scene
        GridPane rootGrid = new GridPane();
        GridPane rightGrid = new GridPane();
        FlowPane buttonPane = new FlowPane(10, 10, createLoanBtn, returnLoanBtn, calculateFineBtn);
        buttonPane.setPadding(new Insets(10, 0, 0, 0));

        // Initializes the student table and loads the existing students
        studentTable = new TableView<>();
        studentObservableList = FXCollections.observableArrayList(App.DataStore.getStudents());
        studentTable.setItems(studentObservableList);
        studentTable.setPrefHeight(100);

        // Creates the columns of the student table
        TableColumn<Student, String> studentIdCol = new TableColumn<>("ΑΜ");
        studentIdCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));

        TableColumn<Student, String> studentNameCol = new TableColumn<>("Ονοματεπώνυμο");
        studentNameCol.setCellValueFactory(new PropertyValueFactory<>("fullName"));

        studentTable.getColumns().addAll(studentIdCol, studentNameCol);

        // Initializes the book table with only the available books
        bookTable = new TableView<>();
        bookObservableList = FXCollections.observableArrayList(App.DataStore.getBooks().stream()
                .filter(Book::isAvailable).collect(Collectors.toList()));

        bookTable.setItems(bookObservableList);
        bookTable.setPrefHeight(200);

        // Creates the columns of the book table
        TableColumn<Book, String> bookTitleCol = new TableColumn<>("Τίτλος");
        bookTitleCol.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<Book, String> bookAuthorCol = new TableColumn<>("Συγγραφέας");
        bookAuthorCol.setCellValueFactory(new PropertyValueFactory<>("author"));

        bookTable.getColumns().addAll(bookTitleCol, bookAuthorCol);

        // Filters the student list whenever the student search text changes
        searchStudentField.textProperty().addListener((obs, oldVal, newVal) -> {
            List<Student> filteredStudents = new ArrayList<>();
            String lowerNewVal = newVal.toLowerCase();

            for (Student s : App.DataStore.getStudents()) {
                if (s.getFullName().toLowerCase().contains(lowerNewVal)
                        || s.getStudentId().toLowerCase().contains(lowerNewVal)
                        || s.getDepartment().toLowerCase().contains(lowerNewVal)) {
                    filteredStudents.add(s);
                }
            }

            studentObservableList.setAll(filteredStudents);
        });

        // Filters the available book list whenever the book search text changes
        searchBookField.textProperty().addListener((obs, oldVal, newVal) -> {
            List<Book> filteredBooks = new ArrayList<>();
            String lowerNewVal = newVal.toLowerCase();

            for (Book b : App.DataStore.getBooks()) {
                if (b.isAvailable() && (
                        b.getTitle().toLowerCase().contains(lowerNewVal)
                        || b.getAuthor().toLowerCase().contains(lowerNewVal)
                        || b.getIsbn().toLowerCase().contains(lowerNewVal)
                        || b.getCategory().toLowerCase().contains(lowerNewVal))) {
                    filteredBooks.add(b);
                }
            }

            bookObservableList.setAll(filteredBooks);
        });

        // Configures the layout containing search fields, filters, students, and books
        rightGrid.setHgap(10);
        rightGrid.setVgap(10);
        rightGrid.setPadding(new Insets(10));

        rightGrid.add(new Label("Αναζήτηση Φοιτητή:"), 0, 0);
        rightGrid.add(new Label("Αναζήτηση Βιβλίου:"), 0, 1);
        rightGrid.add(new Label("Φίλτρο Κατάστασης:"), 0, 2);
        rightGrid.add(new Label("Επιλέξτε Φοιτητή:"), 0, 6);
        rightGrid.add(new Label("Επιλέξτε Βιβλίο:"), 0, 8);

        rightGrid.add(searchStudentField, 1, 0);
        rightGrid.add(searchBookField, 1, 1);
        rightGrid.add(showActiveBtn, 1, 2);
        rightGrid.add(showOverdueBtn, 1, 3);
        rightGrid.add(showCompletedBtn, 1, 4);
        rightGrid.add(showAllBtn, 1, 5);
        rightGrid.add(studentTable, 0, 7, 2, 1);
        rightGrid.add(bookTable, 0, 9, 2, 1);
        rightGrid.add(backBtn, 1, 10);

        // Adds all interface components to the main layout
        rootGrid.setPadding(new Insets(15));
        rootGrid.setHgap(20);
        rootGrid.setVgap(10);
        rootGrid.add(loanTable, 0, 0);
        rootGrid.add(buttonPane, 0, 1);
        rootGrid.add(rightGrid, 1, 0, 1, 2);

        // Creates and returns the completed scene
        return new Scene(rootGrid, width, height);
    }

    // Creates and configures the columns of the loan table
    private void createLoanTableColumns() {
        TableColumn<Loan, Integer> idCol = new TableColumn<>("Κωδικός");
        idCol.setCellValueFactory(new PropertyValueFactory<>("loanId"));

        TableColumn<Loan, String> studentCol = new TableColumn<>("Φοιτητής");
        studentCol.setCellValueFactory(new PropertyValueFactory<>("studentName"));

        TableColumn<Loan, String> bookCol = new TableColumn<>("Βιβλίο");
        bookCol.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));

        TableColumn<Loan, String> statusCol = new TableColumn<>("Κατάσταση");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        loanTable.getColumns().addAll(idCol, studentCol, bookCol, statusCol);
        loanTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    // Handles all button actions in the loan management scene
    @Override
    public void handle(MouseEvent event) {
        Object source = event.getSource();

        if (source == createLoanBtn) {
            createLoan();
        } 
        else if (source == returnLoanBtn) {
            returnLoan();
        } 
        else if (source == backBtn) {
            loanTable.setItems(FXCollections.observableArrayList());
            loanTable.refresh();

            SceneCreator mainScene = new MainSceneCreator(400, 300);
            App.getPrimaryStage().setScene(mainScene.createScene());
            App.getPrimaryStage().centerOnScreen();
        }
        else if (source == calculateFineBtn) {
            calculateFine();
        }
        else if (source == showActiveBtn) {
            filterLoans("Ενεργός");
        } 
        else if (source == showOverdueBtn) {
            filterLoans("Καθυστερημένος");
        } 
        else if (source == showCompletedBtn) {
            filterLoans("Ολοκληρωμένος");
        } 
        else if (source == showAllBtn) {
            tableSync();
        }
    }

    // Creates a new loan for the selected student and book
    private void createLoan() {
        Student selectedStudent = studentTable.getSelectionModel().getSelectedItem();
        Book selectedBook = bookTable.getSelectionModel().getSelectedItem();

        if (selectedStudent != null && selectedBook != null) {
            long loans = 0;

            // Counts the active and overdue loans of the selected student
            for (Loan loan : App.DataStore.getLoans()) {
                if (loan.getStudent().getStudentId().equals(selectedStudent.getStudentId())) {
                    String status = loan.getStatus();

                    if (status.equals("Ενεργός") || status.equals("Καθυστερημένος")) {
                        loans++;
                    }
                }
            }

            // Prevents the student from exceeding the maximum allowed number of books
            if (loans >= selectedStudent.getMaxBooks()) {
                Alert alert = new Alert(Alert.AlertType.WARNING,
                        "Ο φοιτητής έχει ήδη δανειστεί τον μέγιστο αριθμό βιβλίων (" + selectedStudent.getMaxBooks() + ").");
                alert.showAndWait();
                return;
            }

            // Creates and stores the new loan
            Loan newLoan = new Loan(selectedStudent, selectedBook);
            App.DataStore.addLoan(newLoan);
            loanObservableList.add(newLoan);
            selectedBook.setAvailable(false);
            bookObservableList.remove(selectedBook);
            loanTable.refresh();
            bookTable.refresh();

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Ο δανεισμός καταχωρήθηκε.");
            alert.showAndWait();
        } 
        else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Πρέπει να επιλέξετε φοιτητή και βιβλίο.");
            alert.showAndWait();
        }
    }

    // Processes the return of the selected active loan
    private void returnLoan() {
        Loan selectedLoan = loanTable.getSelectionModel().getSelectedItem();

        if (selectedLoan != null && selectedLoan.getStatus().equals("Ενεργός")) {
            selectedLoan.returnBook(LocalDate.now());

            // Adds the returned book back to the list of available books
            if (selectedLoan.getBook().isAvailable() && !bookObservableList.contains(selectedLoan.getBook())) {
                bookObservableList.add(selectedLoan.getBook());
                bookTable.refresh();
            }

            loanTable.refresh();

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Το βιβλίο επιστράφηκε.");
            alert.showAndWait();
        }
        else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Πρέπει να επιλέξετε ενεργό δανεισμό.");
            alert.showAndWait();
        }
    }

    // Calculates and stores a fine for the selected overdue loan
    private void calculateFine() {
        Loan selectedLoan = loanTable.getSelectionModel().getSelectedItem();

        if (selectedLoan != null && selectedLoan.getStatus().equals("Καθυστερημένος")) {

            // Checks whether a fine has already been created for the selected loan
            boolean alreadyFined = App.DataStore.getFines().stream()
                    .anyMatch(fine -> fine.getLoan().getLoanId() == selectedLoan.getLoanId());

            if (alreadyFined) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION,
                        "Το πρόστιμο έχει ήδη καταχωρηθεί για αυτόν τον δανεισμό.");
                alert.showAndWait();
                return;
            }

            // Creates and stores the new fine
            Fine newFine = new Fine(selectedLoan);
            App.DataStore.addFine(newFine);

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Το πρόστιμο καταχωρήθηκε.");
            alert.showAndWait();
        } 
        else {
            Alert alert = new Alert(Alert.AlertType.WARNING,
                    "Επιλέξτε καθυστερημένο δανεισμό για υπολογισμό προστίμου.");
            alert.showAndWait();
        }
    }

    // Filters the displayed loans according to their current status
    private void filterLoans(String status) {
        if (status.equals("Προβολή δανεισμών")) {
            loanObservableList.setAll(App.DataStore.getLoans());
        } 
        else {
            List<Loan> filtered = new ArrayList<>();

            for (Loan loan : App.DataStore.getLoans()) {
                if (loan.getStatus().equals(status)) {
                    filtered.add(loan);
                }
            }

            loanObservableList.setAll(filtered);
        }
    }

    // Synchronizes the loan table with the current application data
    private void tableSync() {
        loanObservableList.setAll(App.DataStore.getLoans());
        loanTable.refresh();
    }
}