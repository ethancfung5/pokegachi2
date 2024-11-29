package com.example;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Transistions {
    @FXML
    public static void switchToNewGame() throws IOException {
        App.setRoot("newGame");
    }

    /**
     * Switch to the "Load Game" screen.
     */
    @FXML
    public static void switchToLoadGame() throws IOException {
        App.setRoot("loadGame");
    }
    public static void switchToStore() throws IOException {
        App.setRoot("store");
    }

    /**
     * Switch to the "Main Game" screen.
     */
    @FXML
    public static void switchToMain() throws IOException {
        App.setRoot("mainGame");
    }

    /**
     * Switch to the "Third Screen" screen.
     */
    @FXML
    public static void switchToThird() throws IOException {
        App.setRoot("store");
    }
    @FXML
    public static void switchToSettings() throws IOException {
        App.setRoot("settings");
    }
    @FXML
    public static void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
    @FXML
    public void goHome() throws IOException {
        App.setRoot("primary");
    }

    @FXML
    public static void switchToInventory() throws IOException {
        App.setRoot("inventory");
    }

    @FXML
    public static void switchToParentalControls() throws IOException {
        App.setRoot("parentalControl");
    }

    @FXML
    public static void switchToStatistics() throws IOException {
        App.setRoot("statistics");
    }

    @FXML
    public static void switchToParentSettings() throws IOException {
        App.setRoot("parentSettings");
    }

    @FXML
    public static void switchToParentMain() throws IOException {
        App.setRoot("parentalControl");
    }

    @FXML
    public static void switchToLogIn() throws IOException {
        App.setRoot("logIn");
    }
    @FXML
    public void switchToTutorialOne() throws IOException {
        App.setRoot("tutorial1");
    }
    @FXML
    public static void startTutorial() throws IOException {
        App.setRoot("tutorial1");
    }
    @FXML
    public void switchToTutorialTwo() throws IOException {
        App.setRoot("tutorial2");
    }
    @FXML
    public void switchToTutorialThree() throws IOException {
        App.setRoot("tutorial3");
    }
    @FXML
    public void switchToTutorialFour() throws IOException {
        App.setRoot("tutorial4");
    }
    @FXML
    public void switchToTutorialFive() throws IOException {
        App.setRoot("tutorial5");
    }

}