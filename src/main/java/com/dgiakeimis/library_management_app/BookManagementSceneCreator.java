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
import javafx.stage.Stage;

public class BookManagementSceneCreator extends SceneCreator implements EventHandler<MouseEvent> {

    // Layout components used to organize the book management interface
    FlowPane buttonFlowPane;
    GridPane rootGridPane, inputFieldsPane;

    // Buttons used for book management operations and navigation
    Button newBookBtn, editBookBtn, deleteBookBtn, backBookBtn;

    // Labels for the book input fields
    Label titleLbl, authorLbl, isbnLbl, publisherLbl, yearLbl, categoryLbl, availableLbl;

    // Stores a newly created book before it is added to the application data
    Book newBook;

    // Input fields used to enter and edit book information
    TextField titleField, authorField, isbnField, publisherField, yearOfPublicationField, categoryField;

    // Indicates whether a book is available for borrowing
    CheckBox availableCheckBox;

    Stage stage;

    // Table used to display the books stored in the application
    TableView<Book> bookManagementTableView;

    // Observable list used to display and update book data in the table
    private static final ObservableList<Book> booklist = FXCollections.observableArrayList(App.DataStore.getBooks());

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
    public void addBook(String isbn, String title, String author, String publisher, int year, String category, boolean available) {
        newBook = new Book(isbn, title, author, publisher, year, category, available);
        App.DataStore.addBook(newBook);
        booklist.add(newBook);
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
                String title = titleField.getText();
                String author = authorField.getText();
                String isbn = isbnField.getText();
                String publisher = publisherField.getText();
                int year = Integer.parseInt(yearOfPublicationField.getText().trim());
                String category = categoryField.getText();
                boolean available = availableCheckBox.isSelected();

                addBook(isbn, title, author, publisher, year, category, available);
                tableSync();
                clearTextFields();
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Σφάλμα εισόδου");
                alert.setHeaderText("Μη έγκυρες αριθμητικές τιμές");
                alert.setContentText("Βεβαιώσου ότι το έτος είναι αριθμός.");
                alert.showAndWait();
            }
        }
        // Deletes the selected book from the application data
        else if (source == deleteBookBtn) {
            Book selected = bookManagementTableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                App.DataStore.removeBook(selected);
                booklist.remove(selected);
                tableSync();
                clearTextFields();
            }
        }
        // Updates the selected book using the values entered in the input fields
        else if (source == editBookBtn) {
            Book selected = bookManagementTableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                try {
                    selected.setTitle(titleField.getText());
                    selected.setAuthor(authorField.getText());
                    selected.setIsbn(isbnField.getText());
                    selected.setPublisher(publisherField.getText());
                    selected.setYear(Integer.parseInt(yearOfPublicationField.getText().trim()));
                    selected.setCategory(categoryField.getText());
                    selected.setAvailable(availableCheckBox.isSelected());
                    tableSync();
                    bookManagementTableView.refresh();
                    clearTextFields();
                } catch (NumberFormatException ex) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Σφάλμα επεξεργασίας");
                    alert.setHeaderText("Μη έγκυρες αριθμητικές τιμές");
                    alert.setContentText("Βεβαιώσου ότι το έτος είναι αριθμός.");
                    alert.showAndWait();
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
        bookManagementTableView.getItems().setAll(booklist);
    }

    // Clears all book input fields after an operation is completed
    private void clearTextFields() {
        titleField.clear();
        authorField.clear();
        isbnField.clear();
        publisherField.clear();
        yearOfPublicationField.clear();
        categoryField.clear();
        availableCheckBox.setSelected(false);
    }
}