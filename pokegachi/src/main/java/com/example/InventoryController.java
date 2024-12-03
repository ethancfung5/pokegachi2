package com.example;

import java.io.IOException;
import java.net.URL;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

/**
 * Controller for managing the inventory screen in the application.
 * <p>
 * This class allows players to interact with their inventory, view and select items,
 * and consume items to update their pet's statistics. It also provides keybindings
 * for navigation and gameplay-related actions.
 * 
 * @author Group 9
 * @version 1.0
 */

public class InventoryController implements Initializable {

    @FXML
    private Label CharacterLabel;

    @FXML
    private ProgressBar health;

    @FXML
    private ProgressBar hunger;

    @FXML
    private ProgressBar sleepiness;

    @FXML
    private ProgressBar happiness;

    @FXML
    private Text balance;

    @FXML
    private ImageView Character;

    @FXML
    private Label inventoryBalanceLabel;

    @FXML
    private GridPane inventoryGrid;

    @FXML
    private Label healthStat;

    @FXML
    private Label hungryStat;

    @FXML
    private Label sleepStat;

    @FXML
    private Label happyStat;

    @FXML
    private Label errorMessageLabel;

    private Pet pet;

    private Player player; // Reference to player instance

    private Inventory inventory; // Reference to inventory instance

    private VBox selectedItemBox = null; // Currently selected inventory item
    private Item selectedItem = null; // Item corresponding to the selected inventory slot

    /**
     * Sets up keybindings for various actions, such as consuming items,
     * switching to the main game screen, or accessing the store.
     */
    private void setupKeybinds() {
        Scene scene = App.getScene();
        scene.setOnKeyPressed(event -> {
            try {
                if (event.getCode() == KeyCode.U) {
                    consumeItem();
                } else if (event.getCode() == KeyCode.G) {
                    switchToMain();
                } else if (event.getCode() == KeyCode.S) {
                    switchToStore();
                } else if (event.getCode() == KeyCode.ESCAPE) {
                    Transistions.switchToPrimary();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Removes keybindings when the controller is no longer active.
     */
    private void removeKeybinds() {
        Scene scene = App.getScene();
        scene.setOnKeyPressed(null);
    }

    
    /**
     * Initializes the inventory screen, sets up keybindings, and populates the
     * inventory grid with items.
     * 
     * @param url        The location used to resolve relative paths for the root object.
     * @param resources  The resources used to localize the root object.
     */
    @Override
    public void initialize(URL url, ResourceBundle resources) {
        // Load the Player instance
        setupKeybinds();
        this.player = Player.getInstance();
        this.inventory = Inventory.getInstance();
        inventoryBalanceLabel.setText(String.valueOf(this.player.getBalance()));

        // Get the pet instance
        pet = Pet.getInstance();

        // Set initial progress
        updateProgressBars();

        // Set image of pet
        Image image = new Image(getClass()
                .getResourceAsStream("sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + ".gif"));
        Character.setImage(image);
        pet.setResting(false);

        // Set label of pet
        CharacterLabel.setText(pet.getName());

        // Populate the inventory grid
        populateInventoryGrid();
        startGameLoop();

    }

    /**
     * Updates the game loop which refreshes pet stats and savies the game state.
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
     * Start the game loop to update the game state.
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
     * Update the stat labels displayed in the inventory screen with the effects of the selected item.
     * <p>
     * Displays the health, hunger, sleepiness, and happiness bonuses provided by the selected item.
     * 
     * @param item The item effects are displayed on the stats labels.
     */
    private void updateStatsLabels(Item item) {
        healthStat.setText("+" + item.getHealthAddOn());
        hungryStat.setText("+" + item.getHungerAddOn());
        sleepStat.setText("+" + item.getSleepAddOn());
        happyStat.setText("+" + item.getHappyAddOn());
    }

    /**
     * Updates the progress bars for the pet's health, hunger, sleepiness, and happiness.
     */
    public void updateProgressBars() {
        health.setProgress(pet.getHealth() / 100.0);
        hunger.setProgress(pet.getHunger() / 100.0);
        sleepiness.setProgress(pet.getSleepiness() / 100.0);
        happiness.setProgress(pet.getHappiness() / 100.0);
    }

    /**
     * Populates the inventory grid with items and their quantities.
     */
    private void populateInventoryGrid() {
        inventoryGrid.getChildren().clear();
        int column = 0;

        Map<String, String> itemToImageMap = Map.of(
                "Pizza", "pizza-slice.gif",
                "GoldenEgg", "golden_egg.gif",
                "Ramen", "ramen-cute-ramen.gif",
                "Coffee", "coffee.gif",
                "Ball", "ball.gif",
                "WickedHat", "wickedhat.gif");

        List<Map.Entry<Item, Integer>> itemsList = inventory.getItems()
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey(Comparator.comparing(Item::getItemName)))
                .toList();

        for (int i = 0; i < 6; i++) {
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

                itemBox.setUserData(item); // Associate the item with the VBox
                itemBox.setOnMouseClicked(event -> selectItem(itemBox, item));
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

        // Re-highlight the selected item after grid refresh
        maintainSelection();
    }

    /**
     * Handles item selection in the inventory grid, updating the UI to highlight
     * the selected item.
     * <p>
     * 
     * @param itemBox The container representing the selected item.
     * @param item The selected item.
     */
    private void selectItem(VBox itemBox, Item item) {
        if (selectedItemBox != null) {
            selectedItemBox.setStyle("");
        }

        selectedItemBox = itemBox;
        selectedItem = item;
        selectedItemBox.setStyle("-fx-border-color: blue; -fx-border-width: 2px;");
        updateStatsLabels(item);

        System.out.println("Selected item: " + item.getItemName());
    }

    /**
     * Ensures the selected item remains highlighted after refreshing the inventory grid.
     */
    private void maintainSelection() {
        if (selectedItem != null) {
            for (javafx.scene.Node node : inventoryGrid.getChildren()) {
                if (node instanceof VBox itemBox) {
                    Item associatedItem = (Item) itemBox.getUserData();
                    if (selectedItem.equals(associatedItem)) {
                        selectItem(itemBox, selectedItem);
                        return; // Exit after finding and selecting the item
                    }
                }
            }

        }
    }
    
    
    /**
     * Consumes the selected item, updating the pet's stats and inventory quantities.
     */
    @FXML
    private void consumeItem() {
        if (selectedItem == null) {
            System.out.println("No item selected.");
            errorMessageLabel.setText("No item selected.");
            errorMessageLabel.setVisible(true); // Make the label visible
            errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red color
            return;
        }

        int quantity = inventory.getItems().getOrDefault(selectedItem, 0);
        if (quantity > 0) {
            pet.setHealth(Math.min(100, pet.getHealth() + selectedItem.getHealthAddOn()));
            pet.setHunger(Math.min(100, pet.getHunger() + selectedItem.getHungerAddOn()));
            pet.setSleepiness(Math.min(100, pet.getSleepiness() + selectedItem.getSleepAddOn()));
            pet.setHappiness(Math.min(100, pet.getHappiness() + selectedItem.getHappyAddOn()));

            // Special behavior for GoldenEgg
            if ("GoldenEgg".equals(selectedItem.getItemName())) {
                int currentEvolution = pet.getEvolution();
                if (currentEvolution < 3) { // Maximum evolution is 3
                    pet.setEvolution(currentEvolution + 1); // Increment evolution

                    // Set label of pet
                    CharacterLabel.setText(pet.getName());

                    System.out.println("Pet evolved! Current evolution: " + pet.getEvolution());
                } else {
                    System.out.println("Pet has already reached maximum evolution.");
                }
            }

            // consume item
            inventory.removeItem(selectedItem, 1);
            System.out.println("Consumed 1 " + selectedItem.getItemName());
            errorMessageLabel.setVisible(false);
        } else {
            System.out.println("No more " + selectedItem.getItemName() + " to consume.");
            errorMessageLabel.setText("No more " + selectedItem.getItemName() + " to consume.");
            errorMessageLabel.setVisible(true); // Make the label visible
            errorMessageLabel.setStyle("-fx-text-fill: red;"); // Set red color
        }

        populateInventoryGrid();
        updateProgressBars();
    }

    /**
     * Switches to the store screen.
     * 
     * @throws IOException If the FXML file for the store cannot be loaded.
     */
    @FXML
    private void switchToStore() throws IOException {
        removeKeybinds();
        Transistions.switchToStore();
    }

    /**
     * Switches to the main game screen.
     * 
     * @throws IOException If the FXML file for the main screen cannot be loaded.
     */
    @FXML
    private void switchToMain() throws IOException {
        removeKeybinds();
        Transistions.switchToMain();
    }
}