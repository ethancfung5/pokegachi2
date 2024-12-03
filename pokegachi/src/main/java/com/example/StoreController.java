package com.example;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

/**
 * Controller for managing the store functionality in the game.
 * <p>
 * This class handles displaying items, buying and selling items, and managing 
 * the player's inventory. It also integrates the player's stats and provides
 * an interactive interface for navigating through the store.
 * 
 * @author Group 9
 * @version 1.0
 */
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

    @FXML
    private Label itemTypeLabel;

    @FXML
    private ImageView Character;

    @FXML
    private Label CharacterLabel;

    @FXML
    private Label healthStat;

    @FXML
    private Label foodStat;

    @FXML
    private Label sleepStat;

    @FXML
    private Label happyStat;

    @FXML
    private Label errorMessageLabel;

    @FXML
    private ProgressBar health;

    @FXML
    private ProgressBar hunger;

    @FXML
    private ProgressBar sleepiness;

    @FXML
    private ProgressBar happiness;

    @FXML
    private GridPane inventoryGrid;

    private Pet pet;

    private List<Map<String, Object>> storeItems = new ArrayList<>(); // Store item metadata
    private int currentIndex = 0; // Track current image index

    private Player player; // Reference to player instance
    private Inventory inventory; // Reference to inventory instance

    /**
     * Sets up keybindings for store actions and navigation.
     */
    private void setupKeybinds() {
        // Get the current scene
        Scene scene = App.getScene();

        // Add an event handler for key presses
        scene.setOnKeyPressed(event -> {
            MouseEvent dummyEvent = new MouseEvent(
                    MouseEvent.MOUSE_CLICKED, // Event type
                    0, 0, // Scene X, Scene Y
                    0, 0, // Screen X, Screen Y
                    MouseButton.PRIMARY, // Mouse button
                    1, // Click count
                    false, false, false, false, // Shift, Ctrl, Alt, Meta keys
                    false, false, false, false, // Button down flags
                    false, false, // Primary and secondary button flags
                    null // Pick result
            );
            try {
                if (event.getCode() == KeyCode.B) { // Detect Esc key press
                    buyItem(dummyEvent);

                } else if (event.getCode() == KeyCode.S) { // Detect Esc key press
                    sellItem(dummyEvent);

                } else if (event.getCode() == KeyCode.G) { // Detect Esc key press
                    removeKeybinds();
                    Transistions.switchToMain();

                } else if (event.getCode() == KeyCode.I) { // Detect Esc key press
                    removeKeybinds();
                    Transistions.switchToInventory();

                } else if (event.getCode() == KeyCode.ESCAPE) { // Detect Esc key press
                    removeKeybinds();
                    Transistions.switchToPrimary();

                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

    }

    /**
     * Removes keybindings to avoid conflicts when switching screens.
     */
    private void removeKeybinds() {
        Scene scene = App.getScene();
        scene.setOnKeyPressed(null);
    }

    /**
     * Initializes the store screen by setting up the player's inventory,
     * loading store items, and displaying pet and inventory information.
     */
    @FXML
    public void initialize() {
        // Load the Player instance
        setupKeybinds();
        this.player = Player.getInstance();
        this.inventory = Inventory.getInstance();
        storeBalanceLabel.setText(String.valueOf(this.player.getBalance()));

        // Get the pet instance
        pet = Pet.getInstance();

        // Set image of pet
        Image image = new Image(getClass()
                .getResourceAsStream("sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + ".gif"));
        Character.setImage(image);
        pet.setResting(false);

        // Set label of pet
        CharacterLabel.setText(pet.getName());

        // Initialize progress bars
        updateProgressBars();

        // Initialize store items
        loadStoreItems();

        // Display first item
        if (!storeItems.isEmpty()) {
            updateStoreUI();
        }

        // Populate inventory at the bottom
        populateInventoryGrid();

        startGameLoop();
    }

    /**
     * Loads metadata for store items, including their attributes and images.
     */
    private void loadStoreItems() {
        // Define metadata for each item with stats
        storeItems.add(createItem("Pizza", "Type: Food",
                "About: A delicious slice of pizza which restores health and hunger.", 5, 3,
                "pizza-slice.gif", 10, 0, 20, 0));
        storeItems.add(
                createItem("GoldenEgg", "Type: Gift", "About: A rare golden egg which has a cool side effect.", 50, 25,
                        "golden_egg.gif", 100, 100, 0, 100));
        storeItems.add(
                createItem("Ramen", "Type: Food", "About: A warm bowl of ramen which boosts hunger and health.", 5, 3,
                        "ramen-cute-ramen.gif", 15, 0, 30, 5));
        storeItems.add(createItem("Coffee",
                "Type: Food",
                "About: A refreshing cup of coffee which wakes up your pet and reduces hunger and health.", 5, 3,
                "coffee.gif",
                5, 20, 5, 0));
        storeItems.add(createItem("Ball", "Type: Gift", "About: A ball which greatly increases your pet's happiness.",
                5, 3, "ball.gif", 0,
                0, 0, 25));
        storeItems.add(
                createItem("WickedHat", "Type: Gift",
                        "About: A hat found on the ground which is rumoured to make your pet look swaggy!", 5,
                        3, "wickedhat.gif", 0, 0, 0, 25));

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

    
    /**
     * Creates an item with specified attributes.
     * 
     * @param name The name of the item.
     * @param type The type of the item.
     * @param description The description of the item.
     * @param buyPrice The purchase price of the item.
     * @param sellPrice The selling price of the item.
     * @param image The image file name of the item.
     * @param healthAddOn The health stat boost provided by the item.
     * @param sleepAddOn The sleepiness stat boost provided by the item.
     * @param hungerAddOn The hunger stat boost provided by the item.
     * @param happyAddOn The happiness stat boost provided by the item.
     * @return A map containing the item's attributes.
     */
    private Map<String, Object> createItem(String name, String type, String description, int buyPrice, int sellPrice,
            String image,
            int healthAddOn, int sleepAddOn, int hungerAddOn, int happyAddOn) {
        Map<String, Object> item = new HashMap<>();
        item.put("name", name);
        item.put("type", type);
        item.put("description", description);
        item.put("buyPrice", buyPrice);
        item.put("sellPrice", sellPrice);
        item.put("image", image);
        item.put("healthAddOn", healthAddOn);
        item.put("sleepAddOn", sleepAddOn);
        item.put("hungerAddOn", hungerAddOn);
        item.put("happyAddOn", happyAddOn);
        return item;
    }

    /**
     * Updates the statistics UI to display current stats.
     */
    private void updateProgressBars() {
        health.setProgress(pet.getHealth() / 100.0);
        hunger.setProgress(pet.getHunger() / 100.0);
        sleepiness.setProgress(pet.getSleepiness() / 100.0);
        happiness.setProgress(pet.getHappiness() / 100.0);
    }

    /**
     * Updates the store UI to display the current item's attributes.
     */
    private void updateStoreUI() {
        // Get current item data
        Map<String, Object> currentItem = storeItems.get(currentIndex);

        // Update UI elements
        itemNameLabel.setText((String) currentItem.get("name"));
        itemTypeLabel.setText((String) currentItem.get("type"));
        itemDescriptionLabel.setText((String) currentItem.get("description"));
        buyButton.setText("Buy ($" + currentItem.get("buyPrice") + ")");
        sellButton.setText("Sell ($" + currentItem.get("sellPrice") + ")");
        currentItemDisplay.setImage((Image) currentItem.get("imageObject"));

        // Update stats labels
        updateStatsLabels(currentItem);
    }

    /**
    * Updates the stats labels to display the item's stat modifiers.
    * 
    * @param item The map containing the item's attributes, including stat modifiers.
    */
    private void updateStatsLabels(Map<String, Object> item) {
        healthStat.setText("+" + item.get("healthAddOn"));
        foodStat.setText("+" + item.get("hungerAddOn"));
        sleepStat.setText("+" + item.get("sleepAddOn"));
        happyStat.setText("+" + item.get("happyAddOn"));
    }

    /**
    * Updates the game loop for the pet's status and appearance.
    * <p>
    * Adjusts the pet's appearance based on its current happiness, hunger, and resting status.
    */
    public void gameLoop() {
        Image image = null;
        updateProgressBars();
        if (!pet.isResting() && pet.getHappiness() == 0) {
            image = new Image(getClass().getResourceAsStream(
                    "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + "_angry" + ".gif"));
        } else if (!pet.isResting() && pet.getHunger() < 50) {
            image = new Image(getClass().getResourceAsStream(
                    "sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + "_hungry" + ".gif"));
        } else if (!pet.isResting()) {
            image = new Image(getClass()
                    .getResourceAsStream("sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + ".gif"));
        }
        Character.setImage(image);

    }

    /**
    * Starts the game loop to continuously update the pet's status and save the game state.
    * <p>
    * Executes the game loop at a fixed interval of 1 second.
    */
    public void startGameLoop() {
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
        SaveFileManager saveFileManager = new SaveFileManager();
        executor.scheduleAtFixedRate(() -> {
            try {
                gameLoop();
                saveFileManager.writeSaveFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, 0, 1, TimeUnit.SECONDS);
    }

    /**
    * Populates the inventory grid with items from the player's inventory.
    * <p>
    * Displays up to 6 items, including their images and quantities. If the slot is empty, 
    * a placeholder image is used.
     */
    private void populateInventoryGrid() {
        inventoryGrid.getChildren().clear(); // Clear existing nodes
        int column = 0;

        Map<String, String> itemToImageMap = Map.of(
                "Pizza", "pizza-slice.gif",
                "GoldenEgg", "golden_egg.gif",
                "Ramen", "ramen-cute-ramen.gif",
                "Coffee", "coffee.gif",
                "Ball", "ball.gif",
                "WickedHat", "wickedhat.gif"

        );

        List<Map.Entry<Item, Integer>> itemsList = inventory.getItems()
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey(Comparator.comparing(Item::getItemName)))
                .toList();

        for (int i = 0; i < 6; i++) { // Limit to 6 slots
            VBox itemBox = new VBox();
            itemBox.setSpacing(5);
            itemBox.setAlignment(Pos.CENTER);

            ImageView itemImage;
            Label quantityLabel;

            if (i < itemsList.size()) {
                Item item = itemsList.get(i).getKey();
                int quantity = itemsList.get(i).getValue();

                String imageName = itemToImageMap.getOrDefault(item.getItemName(), "box.png");
                itemImage = new ImageView(
                        new Image(getClass().getResourceAsStream("/com/example/StoreItems/" + imageName)));
                quantityLabel = new Label("x" + quantity);
                quantityLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
            } else {
                itemImage = new ImageView(new Image(getClass().getResourceAsStream("/com/example/StoreItems/box.png")));
                quantityLabel = new Label("");
            }

            itemImage.setFitWidth(50);
            itemImage.setFitHeight(50);
            itemImage.setPreserveRatio(true);

            itemBox.getChildren().addAll(itemImage, quantityLabel);
            inventoryGrid.add(itemBox, column, 0);

            column++;
        }
    }

    /**
    * Handles the logic for buying an item from the store.
    * 
    * @param event The mouse event triggered by clicking the buy button.
    */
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

            // Refresh inventory display
            populateInventoryGrid();
            errorMessageLabel.setVisible(false);
        } else {
            System.out.println("Not enough balance to buy " + currentItem.get("name"));
            errorMessageLabel.setText("Not enough balance to buy " + currentItem.get("name"));
            errorMessageLabel.setVisible(true); // Make the label visible
            errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red col
        }
    }

    /**
    * Handles the logic for selling an item from the inventory.
    * 
    * @param event The mouse event triggered by clicking the sell button.
    */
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

            // Refresh inventory display
            populateInventoryGrid();
            errorMessageLabel.setVisible(false);
        } else {
            System.out.println("No " + itemName + " left to sell.");
            errorMessageLabel.setText("No " + itemName + " left to sell.");
            errorMessageLabel.setVisible(true); // Make the label visible
            errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red col
        }
    }

    /**
    * Displays the next item in the store.
    * 
    * @param event The mouse event triggered by clicking the next button.
    */
    @FXML
    void nextItem(MouseEvent event) {
        if (!storeItems.isEmpty()) {
            currentIndex = (currentIndex + 1) % storeItems.size(); // Loop to first item if at the end
            updateStoreUI();
        }
    }

    /**
    * Displays the previous item in the store.
    * 
    * @param event The mouse event triggered by clicking the previous button.
    */
    @FXML
    void previousItem(MouseEvent event) {
        if (!storeItems.isEmpty()) {
            currentIndex = (currentIndex - 1 + storeItems.size()) % storeItems.size(); // Loop to last item if at the
                                                                                       // start
            updateStoreUI();
        }
    }

    /**
    * Returns to the main game screen.
    * 
    * @param event The mouse event triggered by clicking the return button.
    * @throws IOException If there is an error transitioning to the main screen.
    */
    @FXML
    void returnToGame(MouseEvent event) throws IOException {
        System.out.println("Return to game");
        Transistions.switchToMain();
    }

    /**
    * Opens the inventory screen.
    * 
    * @param event The mouse event triggered by clicking the inventory button.
    * @throws IOException If there is an error transitioning to the inventory screen.
    */
    @FXML
    void openInventory(MouseEvent event) throws IOException {
        System.out.println("Open inventory");
        Transistions.switchToInventory();
    }
}