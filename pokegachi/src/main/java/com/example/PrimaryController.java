package com.example;

import java.time.Duration;
import java.time.LocalTime; // import the LocalTime class

import org.json.JSONObject;

import javafx.application.Platform;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Controller for the primary application interface.
 * <p>
 * This class manages the main menu, controls navigation to other screens, enforces parental control restrictions,
 * and records session play statistics.
 * 
 * @author Group 9
 * @version 1.0
 */
public class PrimaryController {

    @FXML
    private Button closeButton;

    @FXML
    private Button parentalControlButton;

    @FXML
    private VBox mainVBox; // The main container for all UI elements

    @FXML
    private StackPane rootPane; // Root container (must be added to FXML)

    @FXML
    private VBox overlayVBox; // The overlay VBox (must be added to FXML)

    // Example condition
    private boolean canPlay = true; // Set this based on your logic

    // From parental controls, all updated by readParentalControls();
    private JSONObject savedGameData;
    private LocalTime start;        // earliest allowable play time
    private LocalTime end;          // latest allowable play time
    private int totalSessions;      // number of sessions played
    private int totalTimePlayed;    // total time this game has been played, in seconds

    // for playtime
    private LocalTime sessionStartTime;
    private LocalTime sessionEndTime;

    /**
     * Initializes the primary controller.
     * <p>
     * Reads parental controls, updates the UI based on parental control conditions,
     * and sets the session start time.
     */
    @FXML
    public void initialize() {
        readParentalControls();
        updateUIBasedOnCondition();
        // Keep Parental Controls and Exit enabled
        parentalControlButton.setDisable(false);
        closeButton.setDisable(false);

        // get the start time of the current session
        sessionStartTime = LocalTime.now();
    }

    
    /**
     * Retrieves the parental controls JSON file.
     * 
     * @return The parental controls file object.
     */
    private File getParentalControlsJSON() {
        // Read file content
        String relativePath = "src/main/resources/com/example/parentControls.json";
        Path resourcePath = Path.of(relativePath).toAbsolutePath();
        File file = resourcePath.toFile();

        return file;
    }

    /**
     * Reads parental controls from the JSON file and updates relevant fields.
     */
    private void readParentalControls() {
        try {
            // Read file content
            File file = getParentalControlsJSON();
            String fileContent = Files.readString(file.toPath());

            // Parse JSON content using org.json.JSONObject
            savedGameData = new JSONObject(fileContent);
            end   = LocalTime.parse(savedGameData.getString("timeEnd"));
            start = LocalTime.parse(savedGameData.getString("timeStart"));
            totalSessions   = savedGameData.getInt("totalSessions");
            totalTimePlayed = savedGameData.getInt("totalTime");

            // Feedback to the user
            System.out.println("JSON parsed successfully. Saved data: " + savedGameData.toString(2));
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        } catch (org.json.JSONException e) {
            System.err.println("Error parsing JSON: " + e.getMessage());
        } catch (Error e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    /**
     * Updates the UI based on parental control conditions.
     */
    private void updateUIBasedOnCondition() {
        canPlay = LocalTime.now().isAfter(start) && LocalTime.now().isBefore(end);
        if (start == end){
            canPlay = true;
        }
        if (!canPlay) {
            // Disable all elements in the main UI except the Parental Controls button
            for (var node : mainVBox.getChildren()) {
                if (node instanceof Button) {
                    Button button = (Button) node;
                    button.setDisable(!button.equals(closeButton) && !button.equals(parentalControlButton));
                }
            }

            // Show the overlay message
            mainVBox.setVisible(false);
            mainVBox.setDisable(true);
            overlayVBox.setVisible(true);
            overlayVBox.setDisable(false);
        } else {
            // Enable all elements
            for (var node : mainVBox.getChildren()) {
                if (node instanceof Button) {
                    Button button = (Button) node;
                    button.setDisable(false); // Enable all buttons
                }
            }

            // Hide the overlay message
            mainVBox.setVisible(true);
            mainVBox.setDisable(false);
            overlayVBox.setVisible(false);
            overlayVBox.setDisable(true);
        }
    }

    /**
     * Switches to the New Game screen.
     * 
     * @throws IOException If the screen transition fails.
     */
    @FXML
    private void switchToNewGame() throws IOException {
        Transistions.switchToNewGame();
    }

    /**
     * Switches to the Settings screen.
     * 
     * @throws IOException If the screen transition fails.
     */
    @FXML
    private void switchToSettings() throws IOException {
        Transistions.switchToSettings();
    }

    /**
     * Switches to the Load game screen.
     * 
     * @throws IOException If the screen transition fails.
     */
    @FXML
    private void switchToLoadGame() throws IOException {
        Transistions.switchToLoadGame();
    }

    /**
     * Switches to the Main game screen.
     * 
     * @throws IOException If the screen transition fails.
     */
    @FXML
    private void switchToMain() throws IOException {
        Transistions.switchToMain();
    }

    /**
     * Switches to Tutorial one screen.
     * 
     * @throws IOException If the screen transition fails.
     */
    @FXML
    private void switchToTutorialOne() throws IOException {
        Transistions.startTutorial();
    }

    /**
     * Switch to the Third Screen screen.
     * 
     * @throws IOException If the screen transition fails.
     */
    @FXML
    private void switchToThird() throws IOException {
        Transistions.switchToStore();
    }

    /**
     * Switch to the Parental Controls Screen screen.
     * 
     * @throws IOException if the screen transition fails.
     */
    @FXML
    private void switchToParentalControls() throws IOException {
        Transistions.switchToParentalControls();
    }

    /**
     * Switch to the Parental Controls Screen screen.
     * 
     * @throws IOException if the screen transition fails.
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
    /*
     * private void switchScene(String fxmlPath) {
     * try {
     * // Load the new scene
     * FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
     * Parent root = loader.load();
     * 
     * // Get the current stage and set the new scene
     * Stage stage = (Stage) closeButton.getScene().getWindow();
     * Scene scene = new Scene(root);
     * stage.setScene(scene);
     * stage.show();
     * 
     * System.out.println("Navigating to " + fxmlPath);
     * } catch (IOException e) {
     * showErrorAlert("Error Switching Scene", "Failed to load the scene: " +
     * fxmlPath);
     * }
     * }
     */


    /**
    *  Writing the exit times to parental controls json
    */
    private void writeSessionEndParentalStatistics() {
        File file = getParentalControlsJSON();

        // refresh the parental controls file, in case it was edited in the parental controls page.
        readParentalControls(); // most importantly, updates savedGameData variable.

        // update playtime and session time
        sessionEndTime = LocalTime.now();
        Duration playDuration = Duration.between(sessionStartTime, sessionEndTime);

        // Debug output
        // System.out.printf("Start time: %s\nEnd time: %s\nDuration: %s\n", sessionStartTime.toString(), sessionEndTime.toString(), playDuration.toString());
        
        savedGameData.put("totalTime", totalTimePlayed += playDuration.toSeconds());
        savedGameData.put("totalSessions", ++totalSessions);

        // Write the updated JSON object back to the file
        try {
            Files.writeString(file.toPath(), savedGameData.toString(2)); // Indented JSON for readability
            System.out.println("Updated totalTime and totalSessions: " + file.getPath());
            System.out.println("Written data: " + savedGameData.toString());
        } catch (IOException e) {
            System.out.println("Error writing to file: " + file.getPath());
            // e.printStackTrace(); // if wanted!
        }
    }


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
            // update total sessions and total play time to the json file
            writeSessionEndParentalStatistics();

            // close the scene
            Stage stage = (Stage) closeButton.getScene().getWindow();
            stage.close();

            // ensures the application closes all running threads and fully closes in the background (solves rolex's issues)
            Platform.exit();
            System.exit(0);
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
