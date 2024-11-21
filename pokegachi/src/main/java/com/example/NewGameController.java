package com.example;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
public class NewGameController extends Application {

  Scene scene;

  @FXML
  private RadioButton bulbRadioButton;

  @FXML
  private RadioButton chadRadioButton;

  @FXML
  private RadioButton squirtRadioButton;

  @FXML
  private Button submitButton;

  @FXML
  private Label errorMessageLabel;

  @FXML
  private TextField nameChoice;

  private String selectedChoice;

  public static void main(String[] args) {
    launch(args); // Launch the JavaFX application
  }

  @Override
  public void start(Stage primaryStage) throws Exception {
    // Create and show the initial scene (with a placeholder label)
    scene = new Scene(createContents());
    primaryStage.setScene(scene);
    scene.getStylesheets().add(getClass().getResource("/com/example/stylesheets/NewGame.css").toExternalForm());
    primaryStage.show();
  }

  private Region createContents() {
    return new Label("Hello World"); // Placeholder for actual UI
  }

  @FXML
  public void initialize() {
    // Create a ToggleGroup for managing radio buttons
    ToggleGroup toggleGroup = new ToggleGroup();

    // Set up the radio buttons with the ToggleGroup
    bulbRadioButton.setToggleGroup(toggleGroup);
    chadRadioButton.setToggleGroup(toggleGroup);
    squirtRadioButton.setToggleGroup(toggleGroup);

    // Set a listener to handle when a RadioButton is selected
    toggleGroup.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
      if (newValue != null) {
        // Save the selected choice
        RadioButton selectedRadioButton = (RadioButton) newValue;
        selectedChoice = selectedRadioButton.getId();
        System.out.println("Selected: " + selectedChoice); // For debugging purposes
      }
    });

    // Add the action listener to the submit button
    submitButton.setOnAction(event -> handleSubmit());
  }

  private void switchToMain() throws IOException {
    // Load the main game scene using the correct path
    Transistions.switchToMain();
    // Add the actual logic to switch scenes
    // Example: App.setRoot("mainGame"); (Ensure App handles this properly)
    System.out.println("Navigating to the main game...");
  }

  // Method to handle the submit button click 
  @FXML
  private void handleSubmit() {
    if(nameChoice.getText().isEmpty()) {
        errorMessageLabel.setText("Please enter a name before proceeding.");
        errorMessageLabel.setVisible(true); // Make the label visible
        errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red color
    }    
    else if (selectedChoice == null) {
      // Set the error message and make it visible
      errorMessageLabel.setText("Please select a character before proceeding.");
      errorMessageLabel.setVisible(true); // Make the label visible
      errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red color
    } else {
      // Hide the error message if a selection is made
      errorMessageLabel.setVisible(false);

      // Proceed to the main game (switch scenes)
      try {
        switchToMain();
      } catch (IOException e) {
        e.printStackTrace();
      }
    }
  }

  // Method to show an alert if no radio button is selected
  private void showAlert(String title, String message) {
    Alert alert = new Alert(AlertType.WARNING);
    alert.setTitle(title);
    alert.setHeaderText(null); // You can leave the header text empty
    alert.setContentText(message);
    alert.showAndWait();
  }

  // Method to get the selected choice
  public String getSelectedChoice() {
    return selectedChoice;
  }
}
