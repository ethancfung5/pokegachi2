package com.example;

import java.io.IOException;

import javafx.fxml.FXML;


/**
 * Utility class that handles scene transitions for the application.
 */
public class Transistions {
    
    /**
     * Switches to the "New Game" screen.
     * 
     * @throws IOException If there is an error loading the new game screen.
     */
    @FXML
    public static void switchToNewGame() throws IOException {
        App.setRoot("newGame");
    }

    /**
     * Switches to the "Load Game" screen.
     * 
     * @throws IOException If there is an error loading the load game screen.
     */
    @FXML
    public static void switchToLoadGame() throws IOException {
        App.setRoot("loadGame");
    }

    /**
     * Switches to the "Store" screen.
     * 
     * @throws IOException If there is an error loading the store screen.
     */
    public static void switchToStore() throws IOException {
        App.setRoot("store");
    }

    /**
     * Switches to the "Main Game" screen.
     * 
     * @throws IOException If there is an error loading the main game screen.
     */
    @FXML
    public static void switchToMain() throws IOException {
        App.setRoot("mainGame");
    }

    /**
     * Switches to the "Third Screen" (Store) screen.
     * 
     * @throws IOException If there is an error loading the third screen.
     */
    @FXML
    public static void switchToThird() throws IOException {
        App.setRoot("store");
    }

    /**
     * Switches to the "Settings" screen.
     * 
     * @throws IOException If there is an error loading the settings screen.
     */
    @FXML
    public static void switchToSettings() throws IOException {
        App.setRoot("settings");
    }

    /**
     * Switches to the "Primary" screen.
     * 
     * @throws IOException If there is an error loading the primary screen.
     */
    @FXML
    public static void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }

    /**
     * Switches to the home screen.
     * 
     * @throws IOException If there is an error loading the home screen.
     */
    @FXML
    public void goHome() throws IOException {
        App.setRoot("primary");
    }
    /**
     * Switches to the "Inventory" screen.
     * 
     * @throws IOException If there is an error loading the inventory screen.
     */
    @FXML
    public static void switchToInventory() throws IOException {
        App.setRoot("inventory");
    }

    /**
     * Switches to the "Parental Controls" screen.
     * 
     * @throws IOException If there is an error loading the parental controls screen.
     */
    @FXML
    public static void switchToParentalControls() throws IOException {
        App.setRoot("parentalControl");
    }

    /**
     * Switches to the "Statistics" screen.
     * 
     * @throws IOException If there is an error loading the statistics screen.
     */
    @FXML
    public static void switchToStatistics() throws IOException {
        App.setRoot("statistics");
    }

    /**
     * Switches to the "Parent Settings" screen.
     * 
     * @throws IOException If there is an error loading the parent settings screen.
     */
    @FXML
    public static void switchToParentSettings() throws IOException {
        App.setRoot("parentSettings");
    }

    /**
     * Switches to the "Parent Main" screen.
     * 
     * @throws IOException If there is an error loading the parent main screen.
     */
    @FXML
    public static void switchToParentMain() throws IOException {
        App.setRoot("parentalControl");
    }

    /**
     * Switches to the "Login" screen.
     * 
     * @throws IOException If there is an error loading the login screen.
     */
    @FXML
    public static void switchToLogIn() throws IOException {
        App.setRoot("logIn");
    }

    /**
     * Switches to the first tutorial screen.
     * 
     * @throws IOException If there is an error loading the first tutorial screen.
     */
    @FXML
    public void switchToTutorialOne() throws IOException {
        App.setRoot("tutorial1");
    }

    /**
     * Starts the tutorial from the first tutorial screen.
     * 
     * @throws IOException If there is an error loading the first tutorial screen.
     */
    @FXML
    public static void startTutorial() throws IOException {
        App.setRoot("tutorial1");
    }

    /**
     * Switches to the second tutorial screen.
     * 
     * @throws IOException If there is an error loading the second tutorial screen.
     */
    @FXML
    public void switchToTutorialTwo() throws IOException {
        App.setRoot("tutorial2");
    }

    /**
     * Switches to the third tutorial screen.
     * 
     * @throws IOException If there is an error loading the third tutorial screen.
     */
    @FXML
    public void switchToTutorialThree() throws IOException {
        App.setRoot("tutorial3");
    }

    /**
     * Switches to the fourth tutorial screen.
     * 
     * @throws IOException If there is an error loading the fourth tutorial screen.
     */
    @FXML
    public void switchToTutorialFour() throws IOException {
        App.setRoot("tutorial4");
    }

    /**
     * Switches to the fifth tutorial screen.
     * 
     * @throws IOException If there is an error loading the fifth tutorial screen.
     */
    @FXML
    public void switchToTutorialFive() throws IOException {
        App.setRoot("tutorial5");
    }
}