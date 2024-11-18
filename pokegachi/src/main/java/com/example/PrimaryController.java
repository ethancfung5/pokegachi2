package com.example;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Button;
import javafx.stage.Stage;


public class PrimaryController {

    @FXML
    private Button closeButton;

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
    @FXML
    private void switchToMain() throws IOException {
        App.setRoot("mainGame");
    }
    @FXML
    private void switchToThird() throws IOException {
        App.setRoot("third");
    }
    @FXML
    private void exit() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}
