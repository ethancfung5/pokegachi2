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
import javafx.scene.control.Label;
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

  @FXML
  private Label errorMessageLabel;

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

  private void loadImage() {
    // Load the image from resources folder
    Image image = new Image(getClass().getResourceAsStream("/com/example/sprites/upload.png"));

    // Set the image to the ImageView
    uploadImage.setImage(image);
  }

  @FXML
  private void handleChooseFileButtonAction(ActionEvent event) {
    try {
      System.out.println("TTTT");
      openFileChooser(event);
    } catch (Exception e) {
      System.err.println("Error while choosing a file: " + e.getMessage());
    }
  }

  @FXML
  private void handleHBoxClick(MouseEvent event) {
    try {
      openFileChooser(event);
    } catch (Exception e) {
      System.err.println("Error while choosing a file: " + e.getMessage());
    }
  }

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

  @FXML
  private void handleCancelButtonAction(ActionEvent event) {
    try {
      Transistions.switchToPrimary(); // Navigate back to the primary scene
      System.out.println("Navigating to the main game...");
    } catch (IOException e) {
      System.err.println("Error navigating to the primary screen: " + e.getMessage());
    }
  }

  private void switchToPrimary() throws IOException {
    // Load the menu scene using the correct path
    Transistions.switchToPrimary();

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

  public void setSavedGameData(File file) throws IOException {
    processFile(file);
  }

  public static void main(String[] args) {
    launch();
  }
}
