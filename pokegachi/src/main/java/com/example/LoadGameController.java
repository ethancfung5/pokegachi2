package com.example;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Optional;

import org.json.JSONObject;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * Controller for handling the load game portion in the game
 * <p>
 * This class allows users to load a saved game by selecting a .json file either through
 * a file chooser or by dragging and dropping a file. It also validates the selected file, 
 * parses its contents, and loads the game data.
 * 
 * @author Group 9
 * @version 1.0
 */
public class LoadGameController extends Application {

  @FXML
  private HBox dropRegion; // Reference to the HBox for styling

  @FXML
  private Button chooseFileButton;

  @FXML
  private ImageView uploadImage;

  @FXML
  private Button okayButton;

  @FXML
  private Button cancelButton;

  @FXML
  private Label errorMessageLabel;

  // Variable to store the parsed JSON data
  private JSONObject savedGameData;

  
  /**
     * Starts the JavaFX application and initialize the load game scene.
     * 
     * @param stage The primary stage for this application.
     * @throws IOException If there is an issue loading the FXML file or CSS stylesheet.
     */
  @Override
  public void start(Stage stage) throws IOException {
    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("loadGame.fxml"));
    HBox root = fxmlLoader.load();

    Scene scene = new Scene(root);

    // Correctly load the CSS file from the resources/stylesheets directory
    scene.getStylesheets().add(getClass().getResource("/com/example/stylesheets/LoadGame.css").toExternalForm());

    stage.setTitle("File Drop Zone");
    stage.setScene(scene);
    stage.show();
  }
  /**
     * Initialize the components and event handlers for the load game screen.
     */
  public void initialize() {
    try {

      loadImage();
      okayButton.setOnAction(event -> handleOkayButtonAction(event));
      cancelButton.setOnAction(event -> handleCancelButtonAction(event));
      chooseFileButton.setOnAction(event -> handleChooseFileButtonAction(event));
      dropRegion.setOnMouseClicked(event -> handleHBoxClick(event));

      errorMessageLabel.setVisible(false);
    } catch (Exception e) {
      System.err.println("Error during initialization: " + e.getMessage());
    }
  }
  /**
     * Loads and sets the upload icon image for the file drop zone.
     */
  private void loadImage() {
    // Load the image from resources folder
    Image image = new Image(getClass().getResourceAsStream("/com/example/sprites/upload.png"));

    // Set the image to the ImageView
    uploadImage.setImage(image);
  }

  /**
  * Handles the action of the "Choose File" button, allowing the user to select a .json file
  * 
  * @param event The action event triggered by the button.
  */
  @FXML
  private void handleChooseFileButtonAction(ActionEvent event) {
    try {
      System.out.println("TTTT");
      openFileChooser(event);
    } catch (Exception e) {
      System.err.println("Error while choosing a file: " + e.getMessage());
    }
  }

  /**
  * Handles a mouse click on the drop region, triggering the file chooser.
  * 
  * @param event The mouse event triggered by the click.
  */
  @FXML
  private void handleHBoxClick(MouseEvent event) {
    try {
      openFileChooser(event);
    } catch (Exception e) {
      System.err.println("Error while choosing a file: " + e.getMessage());
    }
  }

  /**
  * Opens a file chooser dialog for selecting a .json file.
  * 
  * @param event The event triggering the file chooser.
  */
  private void openFileChooser(Event event) {
    try {
      FileChooser fileChooser = new FileChooser();
      fileChooser.setTitle("Open Game File");

      fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));
      fileChooser.getExtensionFilters().add(
          new FileChooser.ExtensionFilter("JSON Files", "*.json"));
      File selectedFile = fileChooser.showOpenDialog(new Stage());
      if (selectedFile != null) {
        processFile(selectedFile);
      }
    } catch (IOException e) {
      System.err.println("Error during file selection: " + e.getMessage());
    }
  }
  /**
  * Handles the drag-over event for the drop region to allow drag and drop.
  * 
  * @param event The drag event.
  */
  @FXML
  private void handleDragOver(DragEvent event) {
    if (event.getDragboard().hasFiles()) {
      // Check if the dragged file is a .json file
      Optional<File> draggedFile = event.getDragboard().getFiles().stream().findFirst();
      if (draggedFile.isPresent() && draggedFile.get().getName().endsWith(".json")) {
        event.acceptTransferModes(TransferMode.COPY_OR_MOVE);
        dropRegion.getStyleClass().add("drop-region-hover");
      }
    }
    event.consume();
  }
  /**
  * Handles the drag-exited event for the drop region, removing hover styling.
  * 
  * @param event The drag event.
  */
  @FXML
  private void handleDragExited(DragEvent event) {
    dropRegion.getStyleClass().remove("drop-region-hover");
    event.consume();
  }

  /**
  * Handles the drag-dropped event for the drop region, processing the dragged file if valid.
  * 
  * @param event The drag event.
  * @throws IOException If there is an error processing the file.
  */
  @FXML
  private void handleDragDropped(DragEvent event) throws IOException {
    Dragboard dragboard = event.getDragboard();
    boolean success = false;

    if (dragboard.hasFiles()) {
      File draggedFile = dragboard.getFiles().get(0);

      // Process only if the file is a .json file
      if (draggedFile.getName().endsWith(".json")) {
        success = true;
        processFile(draggedFile);
      } else {
        System.out.println("Invalid file type. Please use a .json file.");
      }
    }

    dropRegion.getStyleClass().remove("drop-region-hover");
    event.setDropCompleted(success);
    event.consume();
  }

  /**
  * Processes the selected or dragged file then validates its type and parses its content.
  * 
  * @param file The file to process.
  * @throws IOException If there is an error reading the file.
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
        dropRegion.getStyleClass().add("drop-region-hover");
      } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
      } catch (org.json.JSONException e) {
        System.err.println("Error parsing JSON: " + e.getMessage());
      }
      SaveFileManager saveFileManager = new SaveFileManager();
      saveFileManager.loadSaveFile(file);
    } else {
      System.out.println("Invalid file type. Only .json files are allowed.");
    }
  }

  /**
  * Handles the "Okay" button action to proceed to the main game if a valid save file is loaded.
  * 
  * @param event The action event triggered by the button.
  */
  @FXML
  private void handleOkayButtonAction(ActionEvent event) {
    try {
      if (hasSavedGameData()) {
        errorMessageLabel.setVisible(false);
        Transistions.switchToMain(); // Proceed to the main game if a valid save file is loaded
      } else {
        errorMessageLabel.setText("No save file selected. Please choose a file before proceeding");
        errorMessageLabel.setVisible(true); // Make the label visible
        errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red color
        // System.out.println("No save file selected. Please choose a file before
        // proceeding.");
      }
    } catch (IOException e) {
      System.err.println("Error navigating to the main game: " + e.getMessage());
    }
  }

  /**
  * Handles the "Cancel" button action to navigate back to the primary scene.
  * 
  * @param event The action event triggered by the button.
  */
  @FXML
  private void handleCancelButtonAction(ActionEvent event) {
    try {
      Transistions.switchToPrimary(); // Navigate back to the primary scene
      System.out.println("Navigating to the main game...");
    } catch (IOException e) {
      System.err.println("Error navigating to the primary screen: " + e.getMessage());
    }
  }
  /**
  * Gets the saved game data as a {@link JSONObject}.
  * 
  * @return The saved game data.
  */
  public JSONObject getSavedGameData() {
    return savedGameData;
  }

  /**
  * Checks if valid saved game data exists.
  * 
  * @return {@code true} if saved game data is present, {@code false} otherwise.
  */
  public boolean hasSavedGameData() {
    return savedGameData != null;
  }
  /**
  * Sets the saved game data using a {@link JSONObject}.
  * 
  * @param jsonObject The saved game data.
  */
  public void setSavedGameData(JSONObject jsonObject) {
    savedGameData = jsonObject;
  }

  /**
 * Sets the saved game data by processing the specified file.
 * <p>
 * This method validates and processes the provided file, ensuring it is a valid 
 * JSON file. The file's content is then parsed and stored as saved game data.
 * 
 * @param file The file containing saved game data.
 * @throws IOException If an error occurs while reading or processing the file.
 */
  public void setSavedGameData(File file) throws IOException {
    processFile(file);
  }

}
