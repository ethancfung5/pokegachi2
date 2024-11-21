package com.example;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

public class StoreController {

    @FXML
    private Button buyButton;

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
    }

    @FXML
    void openInventory(MouseEvent event) throws IOException {
        System.out.println("Open inventory");
        App.setRoot("inventory");
    }

    @FXML
    void previousItem(MouseEvent event) {
        System.out.println("Previous item");
    }

    @FXML
    void returnToGame(MouseEvent event) throws IOException {
        System.out.println("Return to game");
        App.setRoot("mainGame");
    }

    @FXML
    void sellItem(MouseEvent event) {
        System.out.println("Sell item");
    }

}
