package com.example;

import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.File;
import java.util.List;
import java.util.ArrayList;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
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

    private List<Image> storeImages = new ArrayList<>();
    private int currentIndex = 0; // Track current image index

    private Player player; // Reference to player instance

    @FXML
    public void initialize() {

        this.player=Player.getInstance();
        System.out.println("--->THE PLAYER IS:\n " + this.player);
        System.out.println("--->THE PLAYER BALANCE IS: " + this.player.getBalance());

        storeBalanceLabel.setText(String.valueOf(this.player.getBalance()));

        // Load all images from the StoreItems directory
        File storeItemsDir = new File("src/main/resources/com/example/StoreItems");
        if (storeItemsDir.exists() && storeItemsDir.isDirectory()) {
            for (File file : storeItemsDir.listFiles()){
                if (file.isFile() && (file.getName().endsWith(".png") || file.getName().endsWith(".gif") || file.getName().endsWith(".jpg"))){
                    storeImages.add(new Image(file.toURI().toString()));
                }
            }
        } 

        // Display first image if available
        if(!storeImages.isEmpty()){
            currentItemDisplay.setImage(storeImages.get(0));
        }

    }

    @FXML
    void buyItem(MouseEvent event) {
        System.out.println("Buy item");
    }

    @FXML
    void nextItem(MouseEvent event) {
        System.out.println("Next item");
        
        // Need to implement getting the previous image from a predefined list, based on the current image
        // currentItemDisplay.setImage("[INSERT PREVIOUS IMAGE]");
        if(!storeImages.isEmpty()){
            currentIndex = (currentIndex + 1) % storeImages.size(); // loop back to first image if at end
            currentItemDisplay.setImage(storeImages.get(currentIndex));
        }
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
        if(!storeImages.isEmpty()){
            currentIndex = (currentIndex - 1 + storeImages.size()) % storeImages.size(); // loop back to first image if at end
            currentItemDisplay.setImage(storeImages.get(currentIndex));
        }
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
