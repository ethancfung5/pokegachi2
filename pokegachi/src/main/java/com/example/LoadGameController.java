package com.example;

import org.json.JSONObject;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Optional;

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

  // Variable to store the parsed JSON data
  private JSONObject savedGameData;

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

  public void initialize() {
    loadImage();
    okayButton.setOnAction(event -> handleOkayButtonAction(event));
    cancelButton.setOnAction(event -> handleCancelButtonAction(event));
    chooseFileButton.setOnAction(event -> handleChooseFileButtonAction(event));
    dropRegion.setOnMouseClicked(event -> handleHBoxClick(event));
  }

  private void loadImage() {
    // Load the image from resources folder
    Image image = new Image(getClass().getResourceAsStream("/com/example/sprites/upload.png"));

    // Set the image to the ImageView
    uploadImage.setImage(image);
  }

  @FXML
  private void handleChooseFileButtonAction(ActionEvent event) {
    openFileChooser(event);
  }

  @FXML
  private void handleHBoxClick(MouseEvent event) {
    openFileChooser(event);
  }

  private void openFileChooser(Event event) {
    FileChooser fileChooser = new FileChooser();
    fileChooser.setTitle("Open Game File");

    // Set initial directory to user's home directory
    fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));

    // Restrict file selection to JSON files only
    fileChooser.getExtensionFilters().add(
        new FileChooser.ExtensionFilter("JSON Files", "*.json"));

    // Show the file open dialog
    File selectedFile = fileChooser.showOpenDialog(new Stage());

    // Process the selected file
    if (selectedFile != null) {
      processFile(selectedFile);
    }
  }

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

  @FXML
  private void handleDragExited(DragEvent event) {
    dropRegion.getStyleClass().remove("drop-region-hover");
    event.consume();
  }

  @FXML
  private void handleDragDropped(DragEvent event) {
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

  private void processFile(File file) {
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
    } else {
      System.out.println("Invalid file type. Only .json files are allowed.");
    }
  }

  @FXML
  private void handleOkayButtonAction(ActionEvent event) {
    try {
      if (hasSavedGameData()) {
        switchToMain(); // Proceed to the main game if a valid save file is loaded
      } else {
        System.out.println("No save file selected. Please choose a file before proceeding.");
      }
    } catch (IOException e) {
      System.err.println("Error navigating to the main game: " + e.getMessage());
    }
  }

  @FXML
  private void handleCancelButtonAction(ActionEvent event) {
    try {
      switchToPrimary(); // Navigate back to the primary scene
    } catch (IOException e) {
      System.err.println("Error navigating to the primary screen: " + e.getMessage());
    }
  }

  private void switchToMain() throws IOException {
    // Load the main game scene using the correct path
    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/mainGame.fxml"));
    Parent root = loader.load();

    // Get the current stage and set the new scene
    Stage stage = (Stage) okayButton.getScene().getWindow();
    Scene mainGameScene = new Scene(root);
    stage.setScene(mainGameScene);
    stage.show();

    // Add the actual logic to switch scenes
    // Example: App.setRoot("mainGame"); (Ensure App handles this properly)
    System.out.println("Navigating to the main game...");
  }

  private void switchToPrimary() throws IOException {
    // Load the menu scene using the correct path
    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/primary.fxml"));
    Parent root = loader.load();

    // Get the current stage and set the new scene
    Stage stage = (Stage) cancelButton.getScene().getWindow();
    Scene primaryScene = new Scene(root);
    stage.setScene(primaryScene);
    stage.show();

    // Add the actual logic to switch scenes
    // Example: App.setRoot("mainGame"); (Ensure App handles this properly)
    System.out.println("Navigating to the menu screen...");
  }

  public JSONObject getSavedGameData() {
    return savedGameData;
  }

  public boolean hasSavedGameData() {
    return savedGameData != null;
  }

  public void setSavedGameData(JSONObject jsonObject) {
    savedGameData = jsonObject;
  }

  public void setSavedGameData(File file) {
    processFile(file);
  }

  public static void main(String[] args) {
    launch();
  }
}
