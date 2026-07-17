package com.dgiakeimis.library_management_app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.FlowPane;

public class BookManagementSceneCreator extends SceneCreator implements EventHandler<MouseEvent> {

    // Layout components used to organize the book management interface
    FlowPane buttonFlowPane;
    GridPane rootGridPane, inputFieldsPane;

    // Buttons used for book management operations and navigation
    Button newBookBtn, editBookBtn, deleteBookBtn, backBookBtn;

    // Labels for the book input fields
    Label titleLbl, authorLbl, isbnLbl, publisherLbl, yearLbl, categoryLbl, availableLbl;

    // Input fields used to enter and edit book information
    TextField titleField, authorField, isbnField, publisherField, yearOfPublicationField, categoryField;

    // Indicates whether a book is available for borrowing
    CheckBox availableCheckBox;

    // Table used to display the books stored in the application
    TableView<Book> bookManagementTableView;

    // Observable list used to display and update book data in the table
    private final ObservableList<Book> bookList = FXCollections.observableArrayList();

    // Initializes the interface components and configures the book management scene
    public BookManagementSceneCreator(int width, int height) {
        super(width, height);

        rootGridPane = new GridPane();
        buttonFlowPane = new FlowPane();

        // Creates the labels for the book input fields
        titleLbl = new Label("Εισαγωγή\nτίτλου:");
        authorLbl = new Label("Συγγραφέας:");
        isbnLbl = new Label("ISBN:");
        publisherLbl = new Label("Εκδότης:");
        yearLbl = new Label("Έτους\nέκδοσης:");
        categoryLbl = new Label("Κατηγορία:");
        availableLbl = new Label("Διαθεσιμ\n-ότητας:");

        // Creates the input fields used for entering book information
        titleField = new TextField();
        authorField = new TextField();
        isbnField = new TextField();
        publisherField = new TextField();
        yearOfPublicationField = new TextField();
        categoryField = new TextField();
        availableCheckBox = new CheckBox("Διαθεσιμότητα");
        availableCheckBox.setSelected(true);

        // Creates the book management and navigation buttons
        newBookBtn = new Button("Προσθήκη");
        editBookBtn = new Button("Επεξεργασία");
        deleteBookBtn = new Button("Διαγραφή");
        backBookBtn = new Button("Πίσω");

        inputFieldsPane = new GridPane();
        bookManagementTableView = new TableView<>();

        // Configures the layout of the action buttons
        buttonFlowPane.setHgap(10);
        buttonFlowPane.getChildren().addAll(newBookBtn, editBookBtn, deleteBookBtn);
        buttonFlowPane.setAlignment(Pos.BOTTOM_CENTER);

        // Configures the layout of the book input fields
        inputFieldsPane.setAlignment(Pos.TOP_RIGHT);
        inputFieldsPane.setVgap(10);
        inputFieldsPane.setHgap(10);

        // Adds the labels and input fields to the input layout
        inputFieldsPane.add(titleLbl, 0, 0);
        inputFieldsPane.add(titleField, 1, 0);
        inputFieldsPane.add(authorLbl, 0, 1);
        inputFieldsPane.add(authorField, 1, 1);
        inputFieldsPane.add(isbnLbl, 0, 2);
        inputFieldsPane.add(isbnField, 1, 2);
        inputFieldsPane.add(publisherLbl, 0, 3);
        inputFieldsPane.add(publisherField, 1, 3);
        inputFieldsPane.add(yearLbl, 0, 4);
        inputFieldsPane.add(yearOfPublicationField, 1, 4);
        inputFieldsPane.add(categoryLbl, 0, 5);
        inputFieldsPane.add(categoryField, 1, 5);
        inputFieldsPane.add(availableLbl, 0, 6);
        inputFieldsPane.add(availableCheckBox, 1, 6);

        // Adds the table, input fields, and buttons to the main layout
        rootGridPane.setVgap(10);
        rootGridPane.setHgap(10);
        rootGridPane.add(inputFieldsPane, 1, 0);
        rootGridPane.add(bookManagementTableView, 0, 0);
        rootGridPane.add(buttonFlowPane, 0, 2);
        rootGridPane.add(backBookBtn, 1, 2);

        // Connects the buttons to the event handler
        newBookBtn.setOnMouseClicked(this);
        editBookBtn.setOnMouseClicked(this);
        deleteBookBtn.setOnMouseClicked(this);
        backBookBtn.setOnMouseClicked(this);

        // Loads the selected book information into the input fields
        bookManagementTableView.setOnMouseClicked(e -> {
            Book selected = bookManagementTableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                titleField.setText(selected.getTitle());
                authorField.setText(selected.getAuthor());
                isbnField.setText(selected.getIsbn());
                publisherField.setText(selected.getPublisher());
                yearOfPublicationField.setText(String.valueOf(selected.getYear()));
                categoryField.setText(selected.getCategory());
                availableCheckBox.setSelected(selected.isAvailable());
            }
        });

        // Creates and configures the columns of the book table
        TableColumn<Book, String> titleColumn = new TableColumn<>("Τίτλος");
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<Book, String> authorColumn = new TableColumn<>("Συγγραφέας");
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));

        TableColumn<Book, String> isbnColumn = new TableColumn<>("ISBN");
        isbnColumn.setCellValueFactory(new PropertyValueFactory<>("isbn"));

        TableColumn<Book, String> publisherColumn = new TableColumn<>("Εκδότης");
        publisherColumn.setCellValueFactory(new PropertyValueFactory<>("publisher"));

        TableColumn<Book, Integer> yearColumn = new TableColumn<>("Έτος Έκδοσης");
        yearColumn.setCellValueFactory(new PropertyValueFactory<>("year"));

        TableColumn<Book, String> categoryColumn = new TableColumn<>("Κατηγορία");
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));

        TableColumn<Book, Boolean> availableColumn = new TableColumn<>("Διαθεσιμότητα");
        availableColumn.setCellValueFactory(new PropertyValueFactory<>("available"));

        // Adds all configured columns to the book table
        bookManagementTableView.getColumns().addAll(
            titleColumn, authorColumn, isbnColumn, publisherColumn,
            yearColumn, categoryColumn, availableColumn
        );

        // Loads the current book data into the table
        tableSync();
    }

    // Creates a new book and adds it to the application data and observable list
    public void addBook(Book book) {
        App.DataStore.addBook(book);
        tableSync();
    }

    // Creates and returns the book management scene
    @Override
    public Scene createScene() {
        return new Scene(rootGridPane, width, height);
    }

    // Handles all button actions in the book management scene
    @Override
    public void handle(MouseEvent event) {
        Object source = event.getSource();

        // Creates and adds a new book using the values entered in the input fields
        if (source == newBookBtn) {
            try {
                Book newBook = createBookFromInput();
                ensureUniqueIsbn(newBook.getIsbn(), null);
                addBook(newBook);
                clearTextFields();
            } catch (IllegalArgumentException ex) {
                showError("Σφάλμα εισόδου", ex.getMessage());
            }
        }
        // Deletes the selected book from the application data
        else if (source == deleteBookBtn) {
            Book selected = bookManagementTableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                if (isReferencedByLoan(selected)) {
                    showError("Η διαγραφή δεν επιτρέπεται",
                            "Το βιβλίο συνδέεται με ιστορικό δανεισμού και δεν μπορεί να διαγραφεί.");
                    return;
                }
                App.DataStore.removeBook(selected);
                tableSync();
                clearTextFields();
            }
        }
        // Updates the selected book using the values entered in the input fields
        else if (source == editBookBtn) {
            Book selected = bookManagementTableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                try {
                    Book validatedBook = createBookFromInput();
                    ensureUniqueIsbn(validatedBook.getIsbn(), selected);

                    if (hasActiveLoan(selected) && validatedBook.isAvailable()) {
                        throw new IllegalArgumentException(
                                "Ένα βιβλίο με ενεργό δανεισμό δεν μπορεί να δηλωθεί ως διαθέσιμο.");
                    }

                    selected.setTitle(validatedBook.getTitle());
                    selected.setAuthor(validatedBook.getAuthor());
                    selected.setIsbn(validatedBook.getIsbn());
                    selected.setPublisher(validatedBook.getPublisher());
                    selected.setYear(validatedBook.getYear());
                    selected.setCategory(validatedBook.getCategory());
                    selected.setAvailable(validatedBook.isAvailable());
                    tableSync();
                    bookManagementTableView.refresh();
                    clearTextFields();
                } catch (IllegalArgumentException ex) {
                    showError("Σφάλμα επεξεργασίας", ex.getMessage());
                }
            }
        }
        // Returns to the main application menu
        else if (source == backBookBtn) {
            SceneCreator mainScene = new MainSceneCreator(400, 300);
            App.getPrimaryStage().setScene(mainScene.createScene());
            App.getPrimaryStage().centerOnScreen();
        }
    }

    // Synchronizes the table contents with the observable book list
    public void tableSync() {
        bookList.setAll(App.DataStore.getBooks());
        bookManagementTableView.setItems(bookList);
    }

    // Clears all book input fields after an operation is completed
    private void clearTextFields() {
        titleField.clear();
        authorField.clear();
        isbnField.clear();
        publisherField.clear();
        yearOfPublicationField.clear();
        categoryField.clear();
        availableCheckBox.setSelected(true);
    }

    private Book createBookFromInput() {
        int year;
        try {
            year = Integer.parseInt(yearOfPublicationField.getText().trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Το έτος έκδοσης πρέπει να είναι έγκυρος αριθμός.", exception);
        }

        return new Book(
                isbnField.getText(),
                titleField.getText(),
                authorField.getText(),
                publisherField.getText(),
                year,
                categoryField.getText(),
                availableCheckBox.isSelected());
    }

    private void ensureUniqueIsbn(String isbn, Book excludedBook) {
        boolean duplicateExists = App.DataStore.getBooks().stream()
                .anyMatch(book -> book != excludedBook && book.getIsbn().equalsIgnoreCase(isbn));
        if (duplicateExists) {
            throw new IllegalArgumentException("Υπάρχει ήδη βιβλίο με αυτό το ISBN.");
        }
    }

    private boolean hasActiveLoan(Book book) {
        return App.DataStore.getLoans().stream()
                .anyMatch(loan -> loan.getBook() == book && !loan.isReturned());
    }

    private boolean isReferencedByLoan(Book book) {
        return App.DataStore.getLoans().stream()
                .anyMatch(loan -> loan.getBook() == book);
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
