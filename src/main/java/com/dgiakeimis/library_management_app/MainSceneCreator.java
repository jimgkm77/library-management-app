package com.dgiakeimis.library_management_app;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.Insets;

public class MainSceneCreator extends SceneCreator {

    // Initializes the main scene with the specified dimensions
    public MainSceneCreator(int width, int height) {
        super(width, height);
    }

    // Creates and configures the main menu of the application
    @Override
    public Scene createScene() {

        // Creates and styles the main application title
        Label titleLabel = new Label("Σύστημα Διαχείρισης Βιβλιοθήκης");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 20)); 
        VBox.setMargin(titleLabel, new Insets(10));

        // Creates the navigation buttons for the main application features
        Button manageBooksBtn = new Button("Διαχείριση Βιβλίων");
        Button manageStudentsBtn = new Button("Διαχείριση Φοιτητών");
        Button manageLoansBtn = new Button("Διαχείριση Δανεισμών");
        Button manageFinesBtn = new Button("Διαχείριση Πληρωμών");

        // Opens the book management scene
        manageBooksBtn.setOnAction(e -> {
            SceneCreator booksScene = new BookManagementSceneCreator(1100, 500);
            App.getPrimaryStage().setScene(booksScene.createScene());
            App.getPrimaryStage().centerOnScreen();
        });

        // Opens the student management scene
        manageStudentsBtn.setOnAction(e -> {
            SceneCreator studentsScene = new StudentManagementSceneCreator(1200, 500);
            App.getPrimaryStage().setScene(studentsScene.createScene());
            App.getPrimaryStage().centerOnScreen();
        });

        // Opens the loan management scene
        manageLoansBtn.setOnAction(e -> {
            SceneCreator loansScene = new LoanManagementSceneCreator(1200, 700);
            App.getPrimaryStage().setScene(loansScene.createScene());
            App.getPrimaryStage().centerOnScreen();
        });

        // Opens the fine management scene
        manageFinesBtn.setOnAction(e -> {
            SceneCreator finesScene = new FineManagementSceneCreator(800, 500);
            App.getPrimaryStage().setScene(finesScene.createScene());
            App.getPrimaryStage().centerOnScreen();
        });

        // Creates the main vertical layout containing the title and navigation buttons
        VBox layout = new VBox(20, titleLabel,
                               manageBooksBtn,
                               manageStudentsBtn,
                               manageLoansBtn,
                               manageFinesBtn);

        // Configures the spacing and alignment of the main layout
        layout.setPadding(new Insets(30));
        layout.setAlignment(javafx.geometry.Pos.CENTER);

        // Creates and returns the main application scene
        return new Scene(layout, width, height);
    }
}