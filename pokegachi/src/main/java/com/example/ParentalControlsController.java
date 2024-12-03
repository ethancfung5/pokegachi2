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
 * Controller for managing parental controls in the application.
 * <p>
 * This class reads data from the parental controls JSON file and displays
 * the total study time and average study time to the user. It also provides
 * navigation to various parental control sections, including statistics and settings.
 * 
 * @author Group 9
 * @version 1.0
 */
public class ParentalControlsController implements Initializable {

    private static boolean jsonRead = false;

    private static int totalSessions;

    private static int totalTime;

    private static String timeEnd;

    private static String timeStart;

    @FXML
    private Text totalStudyTime;

    @FXML
    private Text averageStudyTime;

    
    /**
     * Initializes the parental controls controller.
     * <p>
     * Reads data from the parental controls JSON file and updates the UI components
     * with total and average study time.
     * 
     * @param url The location used to resolve relative paths for the root object, or null if the location is not known.
     * @param resources The resources used to localize the root object, or null if the root object is not localized.
     */
    @Override
    public void initialize(URL url, ResourceBundle resources) {
        try {
            if (!jsonRead) {
                readParentalControls();
                jsonRead = true;
            }
            if (totalStudyTime != null) {
                totalStudyTime.setText(String.valueOf(totalTime));
            }
            if (averageStudyTime != null) {
                averageStudyTime.setText(String.valueOf(totalTime / totalSessions));
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    /**
     * Switches to the statistics screen.
     * 
     * @throws IOException If there is an error during transition.
     */
    @FXML
    private void switchToStatistics() throws IOException {
        Transistions.switchToStatistics();
    }
    /**
     * Switches to parent settings
     * 
     * @throws IOException If there is an error during transition.
     */
    @FXML
    private void switchToParentSettings() throws IOException {
        Transistions.switchToParentSettings();
    }

    /**
     * Switches to  parent main.
     * 
     * @throws IOException If there is an error during transition.
     */
    @FXML
    private void switchToParentMain() throws IOException {
        Transistions.switchToParentMain();
    }

    /**
     * Switches to primary.
     * 
     * @throws IOException If there is an error during transition.
     */
    @FXML
    private void switchToPrimary() throws IOException {
        Transistions.switchToPrimary();
    }

    /**
     * Reads and parses the parental controls data from a JSON file.
     * <p>
     * This method reads the JSON file containing parental control data, parses the contents,
     * and updates class variables with the retrieved data.
     * 
     * @throws IOException If there is an error reading the file.
     */
    @FXML
    private void readParentalControls() throws IOException {
        try {
            // Read file content
            JSONObject savedGameData;
            // URL url = getClass().getResource("./parentControls.json");
            // System.out.println("Directory of ./ is: " + url.getPath());
            // File file = new File(url.getPath());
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