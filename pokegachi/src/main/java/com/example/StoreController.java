package com.example;

import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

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

    @FXML
    private Label itemNameLabel;

    @FXML
    private Label itemDescriptionLabel;

    private List<Map<String, Object>> storeItems = new ArrayList<>(); // Store item metadata
    private int currentIndex = 0; // Track current image index

    private Player player; // Reference to player instance

    @FXML
    public void initialize() {
        // Load the Player instance
        this.player = Player.getInstance();
        storeBalanceLabel.setText(String.valueOf(this.player.getBalance()));

        // Initialize store items
        loadStoreItems();

        // Display first item
        if (!storeItems.isEmpty()) {
            updateStoreUI();
        }
    }

    private void loadStoreItems() {
        // Define metadata for each item
        storeItems.add(createItem("Pizza", "A delicious slice of pizza which restores health and hunger.", 5, 3, "pizza-slice.gif"));
        storeItems.add(createItem("Golden Egg", "A rare golden egg which has a cool side effect.", 50, 25, "golden_egg.gif"));
        storeItems.add(createItem("Ramen", "A warm bowl of ramen which boosts hunger and health.", 5, 3, "ramen-cute-ramen.gif"));
        storeItems.add(createItem("Coffee", "A refreshing cup of coffee which wakes up your pet and reduces hunger and health.", 5, 3, "coffee.gif"));
        storeItems.add(createItem("Ball", "A ball which greatly increases your pets happiness.", 5, 3, "ball.gif"));
        // Load images into metadata
        for (Map<String, Object> item : storeItems) {
            String imagePath = "src/main/resources/com/example/StoreItems/" + item.get("image");
            File file = new File(imagePath);
            if (file.exists()) {
                System.out.println("Loading image from: " + file.toURI().toString());

                item.put("imageObject", new Image(file.toURI().toString()));
            }
        }
    }

    private Map<String, Object> createItem(String name, String description, int buyPrice, int sellPrice, String image) {
        Map<String, Object> item = new HashMap<>();
        item.put("name", name);
        item.put("description", description);
        item.put("buyPrice", buyPrice);
        item.put("sellPrice", sellPrice);
        item.put("image", image);
        return item;
    }

    private void updateStoreUI() {
        // Get current item data
        Map<String, Object> currentItem = storeItems.get(currentIndex);

        // Update UI elements
        itemNameLabel.setText((String) currentItem.get("name"));
        itemDescriptionLabel.setText((String) currentItem.get("description"));
        buyButton.setText("Buy ($" + currentItem.get("buyPrice") + ")");
        sellButton.setText("Sell ($" + currentItem.get("sellPrice") + ")");
        currentItemDisplay.setImage((Image) currentItem.get("imageObject"));
    }

    @FXML
    void buyItem(MouseEvent event) {
        Map<String, Object> currentItem = storeItems.get(currentIndex);
        int buyPrice = (int) currentItem.get("buyPrice");

        // Check if the player has enough balance
        if (player.getBalance() >= buyPrice) {
            player.setBalance(player.getBalance() - buyPrice);
            storeBalanceLabel.setText(String.valueOf(this.player.getBalance()));
            System.out.println("Bought: " + currentItem.get("name"));
        } else {
            System.out.println("Not enough balance to buy " + currentItem.get("name"));
        }
    }

    @FXML
    void sellItem(MouseEvent event) {
        Map<String, Object> currentItem = storeItems.get(currentIndex);
        int sellPrice = (int) currentItem.get("sellPrice");

        // Update player's balance
        player.setBalance(player.getBalance() + sellPrice);
        storeBalanceLabel.setText(String.valueOf(this.player.getBalance()));
        System.out.println("Sold: " + currentItem.get("name"));
    }

    @FXML
    void nextItem(MouseEvent event) {
        if (!storeItems.isEmpty()) {
            currentIndex = (currentIndex + 1) % storeItems.size(); // Loop to first item if at the end
            updateStoreUI();
        }
    }

    @FXML
    void previousItem(MouseEvent event) {
        if (!storeItems.isEmpty()) {
            currentIndex = (currentIndex - 1 + storeItems.size()) % storeItems.size(); // Loop to last item if at the start
            updateStoreUI();
        }
    }

    @FXML
    void returnToGame(MouseEvent event) throws IOException {
        System.out.println("Return to game");
        Transistions.switchToMain();
    }

    @FXML
    void openInventory(MouseEvent event) throws IOException {
        System.out.println("Open inventory");
        Transistions.switchToInventory();
    }
}