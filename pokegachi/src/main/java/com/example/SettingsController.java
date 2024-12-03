package com.example;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ResourceBundle;

import org.json.JSONObject;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.text.Text;

/**
* Controller class for managing the Settings screen.
* <p>
* This class is responsible for reading and displaying parental control
* statistics such as total study time, average study time, and total sessions.
* It also provides navigation to various screens in the application.
* 
* @author Group 9
* @version 1.0
*/
public class SettingsController implements Initializable {

    private static boolean jsonRead = false;

    private static int totalSessions;

    private static int totalTime;

    private static String timeEnd;

    private static String timeStart;

    @FXML
    private Text totalStudyTime;

    @FXML
    private Text averageStudyTime;

    @FXML
    private Text totalSessionsText;

    
    /**
    * Initializes the Settings screen by reading data from the parental controls
    * JSON file and updating the UI.
    * 
    * @param url The location used to resolve relative paths for the root object
    * @param resources  The resources used to localize the root object
    */
    @Override
    public void initialize(URL url, ResourceBundle resources) {
        try {
            if (!jsonRead) {
                readParentalControls();
                jsonRead = true;
            }
            if (totalStudyTime != null) {
                int minutes = totalTime / 60;
                int seconds = totalTime % 60;
        
                // Format the time as "minutes:seconds"
                String formattedTime = String.format("%d minutes %02d seconds ", minutes, seconds);
                System.out.println("test");
                // Set the formatted time to the TextView
                totalStudyTime.setText(formattedTime);

                totalSessionsText.setText(String.valueOf(totalSessions));
              }
              if (averageStudyTime != null && totalSessions > 0) {
                int averageTimeInSeconds = totalTime / totalSessions;
        
                // Convert averageTimeInSeconds to minutes and seconds
                int minutes = averageTimeInSeconds / 60;
                int seconds = averageTimeInSeconds % 60;
        
                // Format the time as "minutes:seconds"
                String formattedAverageTime = String.format("%d minutes %02d seconds", minutes, seconds);
        
                // Set the formatted time to the TextView
                averageStudyTime.setText(formattedAverageTime);
              }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    /**
    * Navigates to the Parental Controls screen.
    * 
    * @throws IOException If there is an error during navigation.
    */
    @FXML
    private void logIn() throws IOException {
        Transistions.switchToParentalControls();
    }

    /**
     * Navigates to the Statistics screen.
     * 
     * @throws IOException If there is an error during navigation.
     */
    @FXML
    private void switchToStatistics() throws IOException {
        Transistions.switchToStatistics();
    }

    /**
     * Navigates to the Parent Settings screen.
     * 
     * @throws IOException If there is an error during navigation.
     */
    @FXML
    private void switchToParentSettings() throws IOException {
        Transistions.switchToParentSettings();
    }

    /**
     * Navigates to the Parent Main screen.
     * 
     * @throws IOException If there is an error during navigation.
     */
    @FXML
    private void switchToParentMain() throws IOException {
        Transistions.switchToParentMain();
    }

    /**
     * Navigates to the Primary screen.
     * 
     * @throws IOException If there is an error during navigation.
     */
    @FXML
    private void switchToPrimary() throws IOException {
        Transistions.switchToPrimary();
    }

    /**
     * Reads parental control settings from a JSON file and updates internal
     * variables.
     * <p>
     * This method reads the totalSessions, totalTime, timeStart, and
     * timeEnd values from a JSON file to display on the Settings screen.
     * 
     * @throws IOException If there is an error reading the file.
     */
    @FXML
    private void readParentalControls() throws IOException {
        try {
            // Read file content
            JSONObject savedGameData;
            String relativePath = "src/main/resources/com/example/parentControls.json";
            Path resourcePath = Path.of(relativePath).toAbsolutePath();
            File file = resourcePath.toFile();
            String fileContent = Files.readString(file.toPath());
            // Parse JSON content using org.json.JSONObject
            savedGameData = new JSONObject(fileContent);
            totalSessions = savedGameData.getInt("totalSessions");
            totalTime = savedGameData.getInt("totalTime");
            timeEnd = savedGameData.getString("timeEnd");
            timeStart = savedGameData.getString("timeStart");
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
}