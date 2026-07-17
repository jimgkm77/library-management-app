package com.dgiakeimis.library_management_app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.List;

public class FineManagementSceneCreator extends SceneCreator implements EventHandler<MouseEvent> {

    // Table used to display the fines stored in the application
    private TableView<Fine> fineTable;

    // Observable list used to display and update fine data in the table
    private ObservableList<Fine> fineObservableList;

    // Buttons used for filtering fines, processing payments, and navigation
    private Button showPendingBtn, showPaidBtn, payFineBtn, backBtn;

    // Initializes the fine management scene with the specified dimensions
    public FineManagementSceneCreator(int width, int height) {
        super(width, height);
    }

    // Creates and configures the fine management scene
    @Override
    public Scene createScene() {
        // Creates and configures the main layout
        GridPane rootGrid = new GridPane();
        rootGrid.setPadding(new Insets(15));
        rootGrid.setHgap(10);
        rootGrid.setVgap(10);

        // Initializes the fine table and loads the existing fines
        fineTable = new TableView<>();
        fineObservableList = FXCollections.observableArrayList(App.DataStore.getFines());
        fineTable.setItems(fineObservableList);
        createFineTableColumns();

        // Creates the filtering, payment, and navigation buttons
        showPendingBtn = new Button("Εκκρεμή Πρόστιμα");
        showPaidBtn = new Button("Πληρωμένα Πρόστιμα");
        payFineBtn = new Button("Πληρωμή Προστίμου");
        backBtn = new Button("Πίσω");

        // Connects the buttons to the event handler
        showPendingBtn.setOnMouseClicked(this);
        showPaidBtn.setOnMouseClicked(this);
        payFineBtn.setOnMouseClicked(this);
        backBtn.setOnMouseClicked(this);

        // Places the action buttons inside a FlowPane
        FlowPane buttonPane = new FlowPane(10, 10);
        buttonPane.getChildren().addAll(showPendingBtn, showPaidBtn, payFineBtn, backBtn);

        // Adds the fine table and buttons to the main layout
        rootGrid.add(fineTable, 0, 0);
        rootGrid.add(buttonPane, 0, 1);

        // Creates and returns the completed scene
        return new Scene(rootGrid, width, height);
    }

    // Creates and configures the columns of the fine table
    private void createFineTableColumns() {
        TableColumn<Fine, Integer> idCol = new TableColumn<>("Κωδικός Προστίμου");
        idCol.setCellValueFactory(new PropertyValueFactory<>("fineId"));

        TableColumn<Fine, String> studentCol = new TableColumn<>("Φοιτητής");
        studentCol.setCellValueFactory(new PropertyValueFactory<>("studentName"));

        TableColumn<Fine, Double> amountCol = new TableColumn<>("Ποσό");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));

        TableColumn<Fine, String> statusCol = new TableColumn<>("Κατάσταση");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Adds all configured columns to the fine table
        fineTable.getColumns().addAll(idCol, studentCol, amountCol, statusCol);
        fineTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    // Handles all button actions in the fine management scene
    @Override
    public void handle(MouseEvent event) {
        Object source = event.getSource();

        // Displays only pending fines
        if (source == showPendingBtn) {
            filterFines(Fine.STATUS_PENDING);
        }
        // Displays only paid fines
        else if (source == showPaidBtn) {
            filterFines(Fine.STATUS_PAID);
        }
        // Processes the payment of the selected fine
        else if (source == payFineBtn) {
            paySelectedFine();
        }
        // Returns to the main application menu
        else if (source == backBtn) {
            SceneCreator mainScene = new MainSceneCreator(width, height);
            App.getPrimaryStage().setScene(mainScene.createScene());
            App.getPrimaryStage().centerOnScreen();
        }
    }

    // Filters the displayed fines according to their payment status
    private void filterFines(String status) {
        List<Fine> allFines = App.DataStore.getFines();
        List<Fine> filtered = new ArrayList<>();

        for (Fine fine : allFines) {
            if (fine.getStatus().equals(status)) {
                filtered.add(fine);
            }
        }

        // Updates the table with the filtered fine list
        fineObservableList.setAll(filtered);
    }

    // Processes the payment of the selected pending fine
    private void paySelectedFine() {
        Fine selectedFine = fineTable.getSelectionModel().getSelectedItem();

        if (selectedFine != null && Fine.STATUS_PENDING.equals(selectedFine.getStatus())) {
            selectedFine.payFine();
            App.DataStore.updateFine(selectedFine);
            fineObservableList.setAll(App.DataStore.getFines());
            fineTable.refresh();

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Το πρόστιμο πληρώθηκε επιτυχώς!");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Επιλέξτε ένα εκκρεμές πρόστιμο για πληρωμή.");
            alert.showAndWait();
        }
    }

    // Adds a new fine to the application's data storage
    public static void addFine(Fine fine) {
        App.DataStore.addFine(fine);
    }
}
