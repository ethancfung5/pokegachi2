package com.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.io.IOException;

public class PrimaryController {

    @FXML
    private Button closeButton;

    /**
     * Switch to the "New Game" screen.
     */
    @FXML
    private void switchToNewGame() throws IOException {
       Transistions.switchToNewGame();
    }
    @FXML
    private void switchToSettings() throws IOException {
        Transistions.switchToSettings();
    }

    /**
     * Switch to the "Load Game" screen.
     */
    @FXML
    private void switchToLoadGame() throws IOException {
        Transistions.switchToLoadGame();
    }

    /**
     * Switch to the "Main Game" screen.
     */
    @FXML
    private void switchToMain() throws IOException {
       Transistions.switchToMain();
    }

    /**
     * Switch to the "Third Screen" screen.
     */
    @FXML
    private void switchToThird() throws IOException {
        Transistions.switchToStore();
    }

    /**
     * Switch to the "Parental Controls Screen" screen.
     */
    @FXML
    private void switchToParentalControls() throws IOException {
        Transistions.switchToParentalControls();
    }

        /**
     * Switch to the "Parental Controls Screen" screen.
     */
    @FXML
    private void switchToLogIn() throws IOException {
        Transistions.switchToLogIn();
    }

    /**
     * A helper method to load and switch scenes based on the given FXML file path.
     * 
     * @param fxmlPath The path to the FXML file to load.
     */
    /*private void switchScene(String fxmlPath) {
        try {
            // Load the new scene
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            // Get the current stage and set the new scene
            Stage stage = (Stage) closeButton.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

            System.out.println("Navigating to " + fxmlPath);
        } catch (IOException e) {
            showErrorAlert("Error Switching Scene", "Failed to load the scene: " + fxmlPath);
        }
    }*/

    /**
     * Confirms if the user wants to exit the application.
     */
    @FXML
    private void exit() {
        Alert exitAlert = new Alert(Alert.AlertType.CONFIRMATION);
        exitAlert.setTitle("Exit Confirmation");
        exitAlert.setHeaderText(null);
        exitAlert.setContentText("Are you sure you want to exit?");

        // Show the confirmation dialog
        ButtonType result = exitAlert.showAndWait().orElse(ButtonType.CANCEL);

        if (result == ButtonType.OK) {
            Stage stage = (Stage) closeButton.getScene().getWindow();
            stage.close();
        }
    }

    /**
     * Shows an error alert if something goes wrong.
     * 
     * @param title   The title of the alert.
     * @param message The message to display in the alert.
     */
    private void showErrorAlert(String title, String message) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
        errorAlert.setTitle(title);
        errorAlert.setHeaderText(null);
        errorAlert.setContentText(message);
        errorAlert.showAndWait();
    }
}
