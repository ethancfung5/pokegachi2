package com.example;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

public class StoreController {

    @FXML
    private Button buyButton;

    @FXML
    private ImageView currentItemDisplay;

    @FXML
    private Button sellButton;

    @FXML
    private Label storeBalanceLabel;

    @FXML
    void buyItem(MouseEvent event) {
        System.out.println("Buy item");
    }

    @FXML
    void nextItem(MouseEvent event) {
        System.out.println("Next item");

        // Need to implement getting the previous image from a predefined list, based on the current image
        // currentItemDisplay.setImage("[INSERT PREVIOUS IMAGE]");
    }

    @FXML
    void openInventory(MouseEvent event) throws IOException {
        System.out.println("Open inventory");
        Transistions.switchToInventory();
    }

    @FXML
    void previousItem(MouseEvent event) {
        System.out.println("Previous item");

        // Need to implement getting the next image in a predefined list, based on the current image
        // currentItemDisplay.setImage("[INSERT NEXT IMAGE]");
    }

    @FXML
    void returnToGame(MouseEvent event) throws IOException {
        System.out.println("Return to game");
        Transistions.switchToMain();
    }

    @FXML
    void sellItem(MouseEvent event) {
        System.out.println("Sell item");
    }

}
