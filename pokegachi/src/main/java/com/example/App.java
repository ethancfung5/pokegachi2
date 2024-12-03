package com.example;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main entry point for the JavaFX application.
 * <p>
 * This class initializes and launches the primary stage of the application.
 * It handles the loading of FXML files to set up scenes and manages the application's lifecycle.
 * 
 * @author YourTeamName
 * @version 1.0
 */
public class App extends Application {

    private static Scene scene;

    
    /**
     * Start the JavaFX application by setting the initial scene and showing the primary stage.
     * 
     * @param stage The primary stage for this application, onto which the application scene can be set.
     * @throws IOException If there is an issue loading the FXML file.
     */
    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        stage.show();
    }
    public static Scene getScene() {
        return scene;
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch(args);
    }
    

}