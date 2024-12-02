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
     * @param url
     * @param resources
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

    @FXML
    private void logIn() throws IOException {
        Transistions.switchToParentalControls();
    }

    @FXML
    private void switchToStatistics() throws IOException {
        Transistions.switchToStatistics();
    }

    @FXML
    private void switchToParentSettings() throws IOException {
        Transistions.switchToParentSettings();
    }

    @FXML
    private void switchToParentMain() throws IOException {
        Transistions.switchToParentMain();
    }

    @FXML
    private void switchToPrimary() throws IOException {
        Transistions.switchToPrimary();
    }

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