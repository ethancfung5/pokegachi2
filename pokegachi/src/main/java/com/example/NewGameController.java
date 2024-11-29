package com.example;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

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
import javafx.stage.FileChooser;
import java.io.Writer;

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

    private SaveFileManager saveFileManager = new SaveFileManager();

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
        if (nameChoice.getText().isEmpty()) {
            errorMessageLabel.setText("Please enter a name before proceeding.");
            errorMessageLabel.setVisible(true); // Make the label visible
            errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red color
        } else if (selectedChoice == null) {
            // Set the error message and make it visible
            errorMessageLabel.setText("Please select a character before proceeding.");
            errorMessageLabel.setVisible(true); // Make the label visible
            errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red color
        } else {
            // Hide the error message if all validations pass
            errorMessageLabel.setVisible(false);

            // Proceed to save game data and switch to the main scene
            try {
                // Create the FileChooser for saving
                FileChooser fileChooser = new FileChooser();
                fileChooser.setTitle("Save Game Data");
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON Files", "*.json"));
                fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));

                // Show the save dialog
                File selectedFile = fileChooser.showSaveDialog(new Stage());

                if (selectedFile != null) {
                    // Prepare the JSON data to write
                    String jsonData = generateGameDataJson();
                    System.out.println(jsonData);
                    // Write the JSON data to the file
                    try (BufferedWriter writer = new BufferedWriter(new FileWriter(selectedFile))) {
                        writer.write(jsonData);
                        System.out.println("File saved: " + selectedFile.getAbsolutePath());
                    } catch (IOException e) {
                        System.err.println("Error writing to file: " + e.getMessage());
                        showAlert("Save Error", "Failed to save the game data. Please try again.");
                    }
                    saveFileManager.loadSaveFile(selectedFile);
                    // Navigate to the main game scene
                    switchToMain();
                } else {
                    System.out.println("Save operation canceled by the user.");
                }

            } catch (IOException e) {
                e.printStackTrace();
                showAlert("Unexpected Error", "An unexpected error occurred. Please try again.");
            }
        }
    }

    private String generateGameDataJson() {
        return "{\n" +
                "    \"Player\": {\n" +
                "       \"Balance\": 0,\n" +
                "        \"Pet\": {\n" +
                "            \"name\": \"" + nameChoice.getText() + "\",\n" +
                "            \"species\": \"" + selectedChoice + "\",\n" +
                "            \"Evolution\": 1,\n" +
                "            \"Experience\": 0,\n" +
                "            \"isDead\": false,\n" +
                "            \"Health\": 100,\n" +
                "            \"Hunger\": 100,\n" +
                "            \"Sleepiness\": 100,\n" +
                "            \"Happiness\": 100,\n" +
                "            \"resting\": false\n" +
                "        },\n" +
                "        \"Inventory\": {\n" +
                "            \"Items\": [\n" +
                "                {\n" +
                "                    \"Pizza\": {\n" +
                "                        \"healthAddOn\": 10,\n" +
                "                        \"sleepAddOn\": 0,\n" +
                "                        \"hungerAddOn\": 20,\n" +
                "                        \"happyAddOn\": 10,\n" +
                "                        \"itemName\": \"Pizza\",\n" +
                "                        \"itemPrice\": 5\n" +
                "                    },\n" +
                "                    \"quantity\": 0\n" +
                "                },\n" +
                "                {\n" +
                "                    \"GoldenEgg\": {\n" +
                "                        \"healthAddOn\": 100,\n" +
                "                        \"sleepAddOn\": 100,\n" +
                "                        \"hungerAddOn\": 0,\n" +
                "                        \"happyAddOn\": 100,\n" +
                "                        \"itemName\": \"GoldenEgg\",\n" +
                "                        \"itemPrice\": 50\n" +
                "                    },\n" +
                "                    \"quantity\": 0\n" +
                "                },\n" +
                "                {\n" +
                "                    \"Ramen\": {\n" +
                "                        \"healthAddOn\": 15,\n" +
                "                        \"sleepAddOn\": 0,\n" +
                "                        \"hungerAddOn\": 30,\n" +
                "                        \"happyAddOn\": 3,\n" +
                "                        \"itemName\": \"Ramen\",\n" +
                "                        \"itemPrice\": 5\n" +
                "                    },\n" +
                "                    \"quantity\": 0\n" +
                "                },\n" +
                "                {\n" +
                "                    \"Coffee\": {\n" +
                "                        \"healthAddOn\": 5,\n" +
                "                        \"sleepAddOn\": 20,\n" +
                "                        \"hungerAddOn\": 10,\n" +
                "                        \"happyAddOn\": 3,\n" +
                "                        \"itemName\": \"Coffee\",\n" +
                "                        \"itemPrice\": 5\n" +
                "                    },\n" +
                "                    \"quantity\": 0\n" +
                "                },\n" +
                "                {\n" +
                "                    \"WickedHat\": {\n" +
                "                        \"healthAddOn\": 0,\n" +
                "                        \"sleepAddOn\": 0,\n" +
                "                        \"hungerAddOn\": 0,\n" +
                "                        \"happyAddOn\": 25,\n" +
                "                        \"itemName\": \"WickedHat\",\n" +
                "                        \"itemPrice\": 5\n" +
                "                    },\n" +
                "                    \"quantity\": 0\n" +
                "                },\n" +
                "                {\n" +
                "                    \"Ball\": {\n" +
                "                        \"healthAddOn\": 0,\n" +
                "                        \"sleepAddOn\": 0,\n" +
                "                        \"hungerAddOn\": 0,\n" +
                "                        \"happyAddOn\": 25,\n" +
                "                        \"itemName\": \"Ball\",\n" +
                "                        \"itemPrice\": 5\n" +
                "                    },\n" +
                "                    \"quantity\": 0\n" +
                "                }\n" +
                "            ]\n" +
                "        },\n" +
                "        \"Timer\": {\n" +
                "            \"playCooldown\": 0,\n" +
                "            \"vetCooldown\": 0,\n" +
                "            \"exerciseCooldown\": 0,\n" +
                "            \"Break\": false,\n" +
                "            \"Time\": 1500 \n" +
                "        }\n" +
                "    }\n" +
                "}";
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
