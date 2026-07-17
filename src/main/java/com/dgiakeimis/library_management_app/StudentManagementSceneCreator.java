package com.dgiakeimis.library_management_app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.FlowPane;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class StudentManagementSceneCreator extends SceneCreator implements EventHandler<MouseEvent> {

    // Layout components used to organize the student management interface
    FlowPane buttonFlowPane;
    GridPane rootGridPane, inputFieldsPane;

    // Buttons used for student management operations and navigation
    Button newStudentBtn, editStudentBtn, Viewloanbtn, backStudentBtn;

    // Labels used for the student input fields
    Label nameLbl, surnameLbl, phoneNumberLbl, amLbl, emailLbl, departmentLbl, birthdayLbl, MaxBooksLbl;

    // Input fields used to enter and edit student information
    TextField nameField, surnameField, phoneNumberField, amField, emailField, departmentField, birthdayField, MaxBooksField;

    // Observable list used to display and update student data in the table
    private final ObservableList<Student> studentList = FXCollections.observableArrayList();

    // Table used to display the students stored in the application
    private TableView<Student> studentTable;
    
    // Initializes the interface components and configures the student management scene
    public StudentManagementSceneCreator(int width, int height) {
        super(width, height);

        rootGridPane = new GridPane();
        buttonFlowPane = new FlowPane();

        // Creates the labels for the student input fields
        nameLbl = new Label("Όνομα:");
        surnameLbl = new Label("Επώνυμο:");
        amLbl = new Label("Α.Μ:");
        emailLbl = new Label("Email:");
        departmentLbl = new Label("Τμήμα:");
        birthdayLbl = new Label("Ημερομηνία γέννησης:");
        MaxBooksLbl = new Label("Μέγιστος αριθμός\nβιβλίων:");
        phoneNumberLbl = new Label("Τηλέφωνο:");

        // Creates the input fields used for entering student information
        nameField = new TextField();
        surnameField = new TextField();
        amField = new TextField();
        emailField = new TextField();
        departmentField = new TextField();
        birthdayField = new TextField();
        MaxBooksField = new TextField();
        phoneNumberField = new TextField();

        // Creates the student management and navigation buttons
        newStudentBtn = new Button("Νέος Φοιτητής");
        editStudentBtn = new Button("Επεξεργασία");
        Viewloanbtn = new Button("Προβολή Δανεισμών");
        backStudentBtn = new Button("Πίσω");

        inputFieldsPane = new GridPane();
        studentTable = new TableView<>();

        // Configures the layout of the action buttons
        buttonFlowPane.setHgap(10);
        buttonFlowPane.getChildren().addAll(newStudentBtn, editStudentBtn, Viewloanbtn);
        buttonFlowPane.setAlignment(Pos.BOTTOM_CENTER);

        // Configures the layout of the student input fields
        inputFieldsPane.setAlignment(Pos.TOP_RIGHT);
        inputFieldsPane.setVgap(10);
        inputFieldsPane.setHgap(10);

        // Adds the labels and input fields to the input layout
        inputFieldsPane.add(nameLbl, 0, 0);
        inputFieldsPane.add(nameField, 1, 0);
        inputFieldsPane.add(surnameLbl, 0, 1);
        inputFieldsPane.add(surnameField, 1, 1);
        inputFieldsPane.add(amLbl, 0, 2);
        inputFieldsPane.add(amField, 1, 2);
        inputFieldsPane.add(emailLbl, 0, 3);
        inputFieldsPane.add(emailField, 1, 3);
        inputFieldsPane.add(departmentLbl, 0, 4);
        inputFieldsPane.add(departmentField, 1, 4);
        inputFieldsPane.add(birthdayLbl, 0, 5);
        inputFieldsPane.add(birthdayField, 1, 5);
        inputFieldsPane.add(MaxBooksLbl, 0, 6);
        inputFieldsPane.add(MaxBooksField, 1, 6);
        inputFieldsPane.add(phoneNumberLbl, 0, 7);
        inputFieldsPane.add(phoneNumberField, 1, 7);

        // Adds the student table, input fields, and buttons to the main layout
        rootGridPane.setVgap(10);
        rootGridPane.setHgap(10);
        rootGridPane.add(inputFieldsPane, 1, 0);
        rootGridPane.add(studentTable, 0, 0);
        rootGridPane.add(buttonFlowPane, 0, 2);
        rootGridPane.add(backStudentBtn, 1, 2);

        // Connects the buttons to the event handler
        newStudentBtn.setOnMouseClicked(this);
        editStudentBtn.setOnMouseClicked(this);
        Viewloanbtn.setOnMouseClicked(this);
        backStudentBtn.setOnMouseClicked(this);

        // Loads the selected student's information into the input fields
        studentTable.setOnMouseClicked(e -> {
            Student selected = studentTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                nameField.setText(selected.getFirstName());
                surnameField.setText(selected.getLastName());
                amField.setText(selected.getStudentId());
                emailField.setText(selected.getEmail());
                departmentField.setText(selected.getDepartment());
                birthdayField.setText(selected.getBirthDate());
                MaxBooksField.setText(String.valueOf(selected.getMaxBooks()));
                phoneNumberField.setText(String.valueOf(selected.getPhone()));
            }
        });

        // Creates and configures the first name column
        TableColumn<Student, String> nameColumn = new TableColumn<>("Όνομα");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        studentTable.getColumns().add(nameColumn);

        // Creates and configures the last name column
        TableColumn<Student, String> surnameColumn = new TableColumn<>("Επώνυμο");
        surnameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        studentTable.getColumns().add(surnameColumn);

        // Creates and configures the birth date column
        TableColumn<Student, String> birthdayColumn = new TableColumn<>("Ημερομηνία\nγέννησης");
        birthdayColumn.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
        studentTable.getColumns().add(birthdayColumn);

        // Creates and configures the phone number column
        TableColumn<Student, String> phoneNumberColumn = new TableColumn<>("Τηλέφωνο");
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        studentTable.getColumns().add(phoneNumberColumn);

        // Creates and configures the email column
        TableColumn<Student, String> emailColumn = new TableColumn<>("Email");
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        studentTable.getColumns().add(emailColumn);

        // Creates and configures the student registration number column
        TableColumn<Student, String> registrationNumberColumn = new TableColumn<>("Α.Μ");
        registrationNumberColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        studentTable.getColumns().add(registrationNumberColumn);

        // Creates and configures the department column
        TableColumn<Student, String> departmentColumn = new TableColumn<>("Τμήμα");
        departmentColumn.setCellValueFactory(new PropertyValueFactory<>("department"));
        studentTable.getColumns().add(departmentColumn);

        // Creates and configures the maximum number of books column
        TableColumn<Student, Integer> MaxBooksColumn = new TableColumn<>("Μέγιστος αριθμός\nβιβλίων");
        MaxBooksColumn.setCellValueFactory(new PropertyValueFactory<>("maxBooks"));
        studentTable.getColumns().add(MaxBooksColumn);

        // Loads the current student data into the table
        tableSync();
    }

    // Creates a new student and adds it to the application data
    public void addStudent(Student student) {
        App.DataStore.addStudent(student);
        tableSync();
    }

    // Creates and returns the student management scene
    @Override
    public Scene createScene() {
        return new Scene(rootGridPane, width, height);
    }

    // Handles all button actions in the student management scene
    @Override
    public void handle(MouseEvent event) {
        Object source = event.getSource();

        // Creates and adds a new student using the values entered in the input fields
        if (source == newStudentBtn) {
            try {
                int maxBooks = validateStudentInput(null);
                Student newStudent = new Student(
                        nameField.getText(),
                        surnameField.getText(),
                        birthdayField.getText(),
                        phoneNumberField.getText(),
                        emailField.getText(),
                        amField.getText(),
                        departmentField.getText());
                newStudent.setMaxBooks(maxBooks);
                addStudent(newStudent);
                clearTextFields();
            } catch (IllegalArgumentException ex) {
                showAlert("Σφάλμα εισόδου", "Μη έγκυρα στοιχεία φοιτητή", ex.getMessage());
            }
        }

        // Updates the selected student using the values entered in the input fields
        else if (source == editStudentBtn) {
            Student select = studentTable.getSelectionModel().getSelectedItem();
            if (select != null) {
                try {
                    int maxBooks = validateStudentInput(select);
                    select.setFirstName(nameField.getText());
                    select.setLastName(surnameField.getText());
                    select.setBirthDate(birthdayField.getText());
                    select.setEmail(emailField.getText());
                    select.setStudentId(amField.getText());
                    select.setDepartment(departmentField.getText());
                    select.setPhone(phoneNumberField.getText());
                    select.setMaxBooks(maxBooks);
                    tableSync();
                    studentTable.refresh();
                    clearTextFields();
                } catch (IllegalArgumentException ex) {
                    showAlert("Σφάλμα", "Μη έγκυρα στοιχεία φοιτητή", ex.getMessage());
                }
            }
        }

        // Displays all loans associated with the selected student
        else if (source == Viewloanbtn) {
            Student selected = studentTable.getSelectionModel().getSelectedItem();

            if (selected != null) {
                TableView<Loan> loanTable = new TableView<>();

                // Creates the student name column of the loan table
                TableColumn<Loan, String> studentNameColumn = new TableColumn<>("Όνομα Φοιτητή");
                studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));

                // Creates the book title column of the loan table
                TableColumn<Loan, String> bookTitleColumn = new TableColumn<>("Τίτλος Βιβλίου");
                bookTitleColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));

                loanTable.getColumns().addAll(studentNameColumn, bookTitleColumn);

                // Finds all loans associated with the selected student
                ObservableList<Loan> studentLoans = FXCollections.observableArrayList();

                for (Loan loan : App.DataStore.getLoans()) {
                    if (loan.getStudent().getStudentId().equals(selected.getStudentId())) {
                        studentLoans.add(loan);
                    }
                }

                // Replaces the student table with the selected student's loan table
                loanTable.setItems(studentLoans);
                rootGridPane.getChildren().remove(studentTable);
                rootGridPane.add(loanTable, 0, 0);

                // Creates a button for returning to the student table
                Button backButton = new Button("Πίσω");
                backButton.setOnMouseClicked(e1 -> {
                    rootGridPane.getChildren().remove(loanTable);
                    rootGridPane.getChildren().remove(backButton);
                    rootGridPane.add(studentTable, 0, 0);
                });

                rootGridPane.add(backButton, 1, 2);
            } else {
                showAlert("Επιλογή Φοιτητή", "Πρέπει να επιλέξετε έναν φοιτητή για να δείτε τα δανεισμένα βιβλία.", "");
            }
        }

        // Returns to the main application menu
        else if (source == backStudentBtn) {
            SceneCreator mainScene = new MainSceneCreator(400, 300);
            App.getPrimaryStage().setScene(mainScene.createScene());
            App.getPrimaryStage().centerOnScreen();
        }
    }

    // Synchronizes the student table with the current application data
    public void tableSync() {
        studentList.setAll(App.DataStore.getStudents());
        studentTable.setItems(studentList);
    }

    // Clears all student input fields after an operation is completed
    private void clearTextFields() {
        nameField.clear();
        surnameField.clear();
        birthdayField.clear();
        emailField.clear();
        amField.clear();
        departmentField.clear();
        MaxBooksField.clear();
        phoneNumberField.clear();
    }

    private int validateStudentInput(Student excludedStudent) {
        requireNonBlank(nameField.getText(), "Το όνομα είναι υποχρεωτικό.");
        requireNonBlank(surnameField.getText(), "Το επώνυμο είναι υποχρεωτικό.");
        String studentId = requireNonBlank(amField.getText(), "Ο αριθμός μητρώου είναι υποχρεωτικός.");
        String email = requireNonBlank(emailField.getText(), "Το email είναι υποχρεωτικό.");
        requireNonBlank(departmentField.getText(), "Το τμήμα είναι υποχρεωτικό.");
        requireNonBlank(phoneNumberField.getText(), "Το τηλέφωνο είναι υποχρεωτικό.");
        String birthDate = requireNonBlank(birthdayField.getText(), "Η ημερομηνία γέννησης είναι υποχρεωτική.");

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Το email δεν είναι έγκυρο.");
        }

        try {
            LocalDate parsedBirthDate = LocalDate.parse(birthDate);
            if (parsedBirthDate.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Η ημερομηνία γέννησης δεν μπορεί να είναι μελλοντική.");
            }
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("Η ημερομηνία γέννησης πρέπει να έχει μορφή YYYY-MM-DD.", exception);
        }

        int maxBooks;
        try {
            maxBooks = Integer.parseInt(MaxBooksField.getText().trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Ο μέγιστος αριθμός βιβλίων πρέπει να είναι ακέραιος.", exception);
        }
        if (maxBooks <= 0) {
            throw new IllegalArgumentException("Ο μέγιστος αριθμός βιβλίων πρέπει να είναι μεγαλύτερος από το μηδέν.");
        }

        boolean duplicateId = App.DataStore.getStudents().stream()
                .anyMatch(student -> student != excludedStudent
                        && student.getStudentId().equalsIgnoreCase(studentId));
        if (duplicateId) {
            throw new IllegalArgumentException("Υπάρχει ήδη φοιτητής με αυτόν τον αριθμό μητρώου.");
        }

        return maxBooks;
    }

    private String requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }

    // Creates and displays an error alert with the specified information
    private void showAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
