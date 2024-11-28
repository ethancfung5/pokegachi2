package com.example;

import java.io.IOException;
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
    private Inventory inventory; // Reference to inventory instance

    @FXML
    public void initialize() {
        // Load the Player instance
        this.player = Player.getInstance();
        this.inventory = Inventory.getInstance();
        storeBalanceLabel.setText(String.valueOf(this.player.getBalance()));

        // Initialize store items
        loadStoreItems();

        // Display first item
        if (!storeItems.isEmpty()) {
            updateStoreUI();
        }
        Pet.getInstance().startGameTickTimer();
    }

    private void loadStoreItems() {
        // Define metadata for each item
        storeItems.add(createItem("Pizza", "A delicious slice of pizza which restores health and hunger.", 5, 3, "pizza-slice.gif"));
        storeItems.add(createItem("GoldenEgg", "A rare golden egg which has a cool side effect.", 50, 25, "golden_egg.gif"));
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

        // Add missing keys with default values
        item.put("healthAddOn", 0); // Default health add-on value
        item.put("sleepAddOn", 0);  // Default sleep add-on value
        item.put("hungerAddOn", 0); // Default hunger add-on value
        item.put("happyAddOn", 0);  // Default happy add-on value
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
    public void buyItem(MouseEvent event) {
        Map<String, Object> currentItem = storeItems.get(currentIndex);
        int buyPrice = (int) currentItem.get("buyPrice");

        if (player.getBalance() >= buyPrice) {
            player.setBalance(player.getBalance() - buyPrice);
            storeBalanceLabel.setText(String.valueOf(this.player.getBalance()));

            String itemName = (String) currentItem.get("name");
            int healthAddOn = (int) currentItem.getOrDefault("healthAddOn", 0);
            int sleepAddOn = (int) currentItem.getOrDefault("sleepAddOn", 0);
            int hungerAddOn = (int) currentItem.getOrDefault("hungerAddOn", 0);
            int happyAddOn = (int) currentItem.getOrDefault("happyAddOn", 0);

            // Create a temporary Item object
            Item item = new Item(itemName, healthAddOn, sleepAddOn, hungerAddOn, happyAddOn);

            // Check if the item already exists in the inventory
            if (inventory.getItems().containsKey(item)) {
                inventory.addItem(item, 1); // Increment the quantity
            } else {
                inventory.addItem(item, 1); // Add as a new item
            }

            System.out.println("Bought: " + itemName);
            System.out.println("Inventory: " + inventory);
        } else {
            System.out.println("Not enough balance to buy " + currentItem.get("name"));
        }
    }

    @FXML
    public void sellItem(MouseEvent event) {
        Map<String, Object> currentItem = storeItems.get(currentIndex);
        int sellPrice = (int) currentItem.get("sellPrice");

        String itemName = (String) currentItem.get("name");
        int healthAddOn = (int) currentItem.getOrDefault("healthAddOn", 0);
        int sleepAddOn = (int) currentItem.getOrDefault("sleepAddOn", 0);
        int hungerAddOn = (int) currentItem.getOrDefault("hungerAddOn", 0);
        int happyAddOn = (int) currentItem.getOrDefault("happyAddOn", 0);

        // Create a temporary Item object
        Item item = new Item(itemName, healthAddOn, sleepAddOn, hungerAddOn, happyAddOn);

        // Check if the item exists in the inventory
        if (inventory.getItems().containsKey(item) && inventory.getItems().get(item) > 0) {
            inventory.removeItem(item, 1); // Decrement the quantity
            player.setBalance(player.getBalance() + sellPrice);
            storeBalanceLabel.setText(String.valueOf(this.player.getBalance()));

            System.out.println("Sold: " + itemName);
            System.out.println("Inventory: " + inventory);
        } else {
            System.out.println("No " + itemName + " left to sell.");
        }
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