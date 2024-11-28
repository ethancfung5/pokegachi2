package com.example;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import javafx.fxml.FXML;
import org.json.JSONObject;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import java.nio.file.Path;
import javafx.scene.text.Text;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalTime; // import the LocalTime class

public class ParentSettingsController implements Initializable {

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
  private ComboBox<String> startTimeComboBox; // ComboBox for start time

  @FXML
  private ComboBox<String> endTimeComboBox; // ComboBox for end time

  @Override
  public void initialize(URL url, ResourceBundle resources) {
    LocalTime myObj = LocalTime.now();
    System.out.println(myObj);

    try {
      if (!jsonRead) {
        readParentalControls();
        jsonRead = true;
      }

      // Populating ComboBoxes with time options
      ObservableList<String> timeOptions = FXCollections.observableArrayList(
          "00:00", "00:30", "01:00", "01:30", "02:00", "02:30", "03:00", "03:30",
          "04:00", "04:30", "05:00", "05:30", "06:00", "06:30", "07:00", "07:30");

      startTimeComboBox.setItems(timeOptions);
      endTimeComboBox.setItems(timeOptions);

      // Set default values if required
      if (startTimeComboBox != null) {
        startTimeComboBox.setValue("00:00");
      }

      if (endTimeComboBox != null) {
        endTimeComboBox.setValue("00:00");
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
      URL url = getClass().getResource("./parentControls.json");
      System.out.println("Directory of ./ is: " + url.getPath());
      File file = new File(url.getPath());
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

  // Add a method to handle the saving of selected time
  @FXML
  private void saveTimeSettings() {
    String startTime = startTimeComboBox.getValue();
    String endTime = endTimeComboBox.getValue();

    // Convert start and end times to LocalTime objects for comparison
    LocalTime start = LocalTime.parse(startTime);
    LocalTime end = LocalTime.parse(endTime);
    // Check if end time is after start time
    if (end.isBefore(start)) {
      // If end time is before start time, show an error message
      showError("End time must be after start time.");
      return;
    }

    // Save selected times to your JSON file or perform any other actions
    System.out.println("Start time: " + startTime);
    System.out.println("End time: " + endTime);

    // You can now use these time values or save them in your file (modify the JSON
    // file as needed)
  }

  // Helper method to show an error alert
  private void showError(String message) {
    Alert alert = new Alert(AlertType.ERROR);
    alert.setTitle("Invalid Time Selection");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }
}
