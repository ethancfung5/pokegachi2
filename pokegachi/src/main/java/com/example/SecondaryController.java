package com.example;

import java.io.IOException;

import javafx.fxml.FXML;


/**
 * Controller for managing actions in the secondary scene.
 * <p>
 * This class handles scene transitions between the secondary and primary views.
 * 
 * @author Group 9
 * @version 1.0
 */
public class SecondaryController {

    
    /**
     * Switches the current view to the primary scene.
     * <p>
     * This method changes the root of the application to the "primary" scene
     * defined in the FXML file.
     * 
     * @throws IOException If the FXML file for the primary scene cannot be loaded.
     */
    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}