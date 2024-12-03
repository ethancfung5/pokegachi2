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
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.Event;

import java.time.LocalTime; // import the LocalTime class

/**
 * Controller for managing parental settings in the application.
 * <p>
 * This class allows users to configure and save parental controls. You may
 * start and end times for study sessions, revive a pet, and view 
 * study statistics. It reads and writes data to a JSON file to keep settings 
 * and session information.
 * 
 * @author Group 9
 * @version 1.0
 */
public class ParentSettingsController implements Initializable {

  private static boolean jsonRead = false;

  Pet pet;

  private static int totalSessions;
  private static int totalTime;

  private static String timeEnd;
  private static String timeStart;

  private LocalTime start;
  private LocalTime end;

  @FXML
  private Text totalStudyTime;

  @FXML
  private Text averageStudyTime;

  @FXML
  private ComboBox<String> startTimeComboBox; // ComboBox for start time

  @FXML
  private ComboBox<String> endTimeComboBox; // ComboBox for end time

  // Variable to store the parsed JSON data
  private JSONObject savedGameData;

  private File selectedFile;

  private SaveFileManager saveFileManager;

  
  /**
  * Initializes the parent settings controller.
  * <p>
  * Populates ComboBoxes with time options, reads parental controls from a JSON file, 
  * and updates the UI components with session statistics.
  * 
  * @param url The location used to resolve relative paths for the root object, or null if the location is not known.
  * @param resources The resources used to localize the root object, or null if the root object is not localized.
  */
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
          "04:00", "04:30", "05:00", "05:30", "06:00", "06:30", "07:00", "07:30",
          "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30",
          "12:00", "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30",
          "16:00", "16:30", "17:00", "17:30", "18:00", "18:30", "19:00", "19:30",
          "20:00", "20:30", "21:00", "21:30", "22:00", "22:30", "23:00", "23:30");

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
        int minutes = totalTime / 60;
        int seconds = totalTime % 60;

        // Format the time as "minutes:seconds"
        String formattedTime = String.format("%d:%02d", minutes, seconds);
        System.out.println("test");
        // Set the formatted time to the TextView
        totalStudyTime.setText(formattedTime);
      }
      if (averageStudyTime != null && totalSessions > 0) {
        int averageTimeInSeconds = totalTime / totalSessions;

        // Convert averageTimeInSeconds to minutes and seconds
        int minutes = averageTimeInSeconds / 60;
        int seconds = averageTimeInSeconds % 60;

        // Format the time as "minutes:seconds"
        String formattedAverageTime = String.format("%d:%02d", minutes, seconds);

        // Set the formatted time to the TextView
        averageStudyTime.setText(formattedAverageTime);
      }

    } catch (IOException e) {
      System.err.println("Error reading file: " + e.getMessage());
    }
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
   * Revives pet
   * 
   * @throws IOException If there is an error while reviving.
   */
  @FXML
  private void revivePet() throws IOException {
    if (pet == null) {
      openFileChooser();
      pet = Pet.getInstance();
    }
    System.out.println(pet);
    boolean isPetDead = pet.isDead();

    if (isPetDead == true) {
      pet.setDead(false);
      pet.setHappiness(100);
      pet.setHealth(100);
      pet.setHunger(100);
      pet.setSleepiness(100);
      pet.setResting(true);
    }

    System.out.println(saveFileManager.getPlayer().getPet());
    saveFileManager.writeSaveFile();

  }

  /**
   * Opens menu to choose file to revive pet in.
   */
  private void openFileChooser() {
    try {
      FileChooser fileChooser = new FileChooser();
      fileChooser.setTitle("Open Game File");

      fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));
      fileChooser.getExtensionFilters().add(
          new FileChooser.ExtensionFilter("JSON Files", "*.json"));
      selectedFile = fileChooser.showOpenDialog(new Stage());
      if (selectedFile != null) {
        processFile(selectedFile);
      }
    } catch (IOException e) {
      System.err.println("Error during file selection: " + e.getMessage());
    }
  }

  /**
  * Processes the selected JSON file and loads its data.
  * 
  * @param file The selected file.
  * @throws IOException If an error occurs while reading the file.
  */
  private void processFile(File file) throws IOException {
    if (file.getName().endsWith(".json")) {
      try {
        // Read file content
        String fileContent = Files.readString(file.toPath());
        System.out.println("File content read: " + fileContent);

        // Parse JSON content using org.json.JSONObject
        savedGameData = new JSONObject(fileContent);

        // Feedback to the user
        System.out.println("JSON parsed successfully. Saved data: " + savedGameData.toString(2));
      } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
      } catch (org.json.JSONException e) {
        System.err.println("Error parsing JSON: " + e.getMessage());
      }
      saveFileManager = new SaveFileManager();
      saveFileManager.loadSaveFile(file);
    } else {
      System.out.println("Invalid file type. Only .json files are allowed.");
    }
  }

  /**
  * Reads parental controls data from the JSON file.
  * 
  * @throws IOException If an error occurs while reading the file.
  */
  @FXML
  private void readParentalControls() throws IOException {
    try {
      // Read file content
      JSONObject savedGameData;
      // URL url = getClass().getResource("./parentControls.json");
      // System.out.println("Directory of ./ is: " + url.getPath());
      // File file = new File(url.getPath());
      // String fileContent = Files.readString(file.toPath());
      String relativePath = "src/main/resources/com/example/parentControls.json";
      Path resourcePath = Path.of(relativePath).toAbsolutePath();
      File file = resourcePath.toFile();
      String fileContent = Files.readString(file.toPath());

      System.out.println(resourcePath);

      // Parse JSON content using org.json.JSONObject
      savedGameData = new JSONObject(fileContent);
      totalSessions = savedGameData.getInt("totalSessions");
      totalTime = savedGameData.getInt("totalTime");

      setEndTime(LocalTime.parse(savedGameData.getString("timeEnd")));
      setStartTime(LocalTime.parse(savedGameData.getString("timeStart")));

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
  * Saves the selected start and end times to the parental controls JSON file.
  */
  @FXML
  private void saveTimeSettings() {
    String startTime = startTimeComboBox.getValue();
    String endTime = endTimeComboBox.getValue();

    // Convert start and end times to LocalTime objects for comparison
    setStartTime(LocalTime.parse(startTime));
    setEndTime(LocalTime.parse(endTime));
    // Check if end time is after start time
    if (end.isBefore(start)) {
      // If end time is before start time, show an error message
      showError("End time must be after start time.");
      return;
    }

    // Save selected times to your JSON file or perform any other actions
    System.out.println("Start time: " + startTime);
    System.out.println("End time: " + endTime);

    // Save the times to the JSON file
    try {
      writeParentalControls(startTime, endTime);
      System.out.println("Start time and end time saved successfully.");
    } catch (IOException e) {
      showError("Error saving time settings: " + e.getMessage());
    }
    // You can now use these time values or save them in your file (modify the JSON
    // file as needed)
  }

  /**
  * Writes the updated parental controls to the JSON file.
  * 
  * @param startTime The start time to save.
  * @param endTime The end time to save.
  * @throws IOException If an error occurs while writing to the file.
  */
  private void writeParentalControls(String startTime, String endTime) throws IOException {
    // Read the existing JSON file content
    // URL url = getClass().getResource("./parentControls.json");
    // File file = new File(url.getPath());

    // // Parse existing content into JSONObject
    // String fileContent = Files.readString(file.toPath());

    String relativePath = "src/main/resources/com/example/parentControls.json";
    Path resourcePath = Path.of(relativePath).toAbsolutePath();
    File file = resourcePath.toFile();
    String fileContent = Files.readString(file.toPath());

    JSONObject savedGameData = new JSONObject(fileContent);

    // Update the times
    savedGameData.put("timeStart", startTime);
    savedGameData.put("timeEnd", endTime);

    // Write the updated JSON object back to the file
    Files.writeString(file.toPath(), savedGameData.toString(2)); // Indented JSON for readability
    System.out.println("Saving data to: " + file.getPath());
    System.out.println(fileContent);
  }

  /**
   * Sets the start time variable.
   * 
   * @param newStartTime Start time value.
   */
  public void setStartTime(LocalTime newStartTime) {
    start = newStartTime;
  }
  /**
   * Gets the start time value.
   * 
   * @return The start time value.
   */
  public LocalTime getStartTime() {
    return start;
  }
  
  /**
   * Sets the end time variable.
   * 
   * @param newEndTime End time value.
   */
  public void setEndTime(LocalTime newEndTime) {
    end = newEndTime;
  }

  /**
   * Gets the end time value.
   * 
   * @return The end time value.
   */
  public LocalTime getEndTime() {
    return end;
  }

  /**
  * Helper method to display an error message in an alert dialog.
  * 
  * @param message The error message to display.
  */
  private void showError(String message) {
    Alert alert = new Alert(AlertType.ERROR);
    alert.setTitle("Invalid Time Selection");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }
}
