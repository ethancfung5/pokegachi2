package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;

import java.util.ResourceBundle;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class InventoryController implements Initializable {
    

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

    private Pet pet;

    private Player player; // Reference to player instance

    private Inventory inventory; // Reference to inventory instance

    private VBox selectedItemBox = null; // Currently selected inventory item
    private Item selectedItem = null;   // Item corresponding to the selected inventory slot


    @Override
    public void initialize(URL url, ResourceBundle resources) {
        // Load the Player instance
        this.player = Player.getInstance();
        this.inventory = Inventory.getInstance();
        inventoryBalanceLabel.setText(String.valueOf(this.player.getBalance()));

        // Get the pet instance
        pet = Pet.getInstance();

        // Set initial progress
        updateProgressBars();
        Image image = new Image(getClass().getResourceAsStream("sprites/" + pet.getSpecies().toLowerCase() + pet.getEvolution() + ".gif"));
        Character.setImage(image);
        pet.setResting(false);


        // Populate the inventory grid
        populateInventoryGrid();
        startGameLoop();
        
        
        
        
    }
    public void gameLoop() {
        Image image = null;
        updateProgressBars();
        if(!pet.isResting() && pet.getHappiness() == 0) {
            image = new Image(getClass().getResourceAsStream("sprites/"+pet.getSpecies().toLowerCase()+pet.getEvolution()+"_angry"+".gif"));
        } else if (!pet.isResting() && pet.getHunger() < 50) {
            image = new Image(getClass().getResourceAsStream("sprites/"+pet.getSpecies().toLowerCase()+pet.getEvolution()+"_hungry"+".gif"));
        } else if(!pet.isResting()) {
            image = new Image(getClass().getResourceAsStream("sprites/"+pet.getSpecies().toLowerCase()+pet.getEvolution()+".gif"));
        } 
        Character.setImage(image);

    }
    public void startGameLoop()  {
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
    
    public void updateProgressBars(){
        hunger.setProgress(pet.getHunger() / 100.0);
        sleepiness.setProgress(pet.getSleepiness() / 100.0);
        happiness.setProgress(pet.getHappiness() / 100.0);
    }

    private void populateInventoryGrid() {
        inventoryGrid.getChildren().clear(); // Clear existing nodes
        int column = 0; // Start at the first column
    
        Map<String, String> itemToImageMap = Map.of(
            "Pizza", "pizza-slice.gif",
            "GoldenEgg", "golden_egg.gif",
            "Ramen", "ramen-cute-ramen.gif",
            "Coffee", "coffee.gif",
            "Ball", "ball.gif"
        );
    
        // Create a list of inventory items and their quantities
        List<Map.Entry<Item, Integer>> itemsList = inventory.getItems()
        .entrySet()
        .stream()
        .sorted(Map.Entry.comparingByKey(Comparator.comparing(Item::toString))) // Sort lexicographically by Item's toString()
        .toList();
    
        for (int i = 0; i < 5; i++) { // Only 5 slots
            VBox itemBox = new VBox();
            itemBox.setSpacing(5);
            itemBox.setAlignment(Pos.CENTER);
    
            ImageView itemImage;
            Label quantityLabel;
    
            if (i < itemsList.size()) {
                Item item = itemsList.get(i).getKey();
                int quantity = itemsList.get(i).getValue();
    
                String imageName = itemToImageMap.getOrDefault(item.getItemName(), "box.png");
                itemImage = new ImageView(new Image(getClass().getResourceAsStream("/com/example/StoreItems/" + imageName)));
                quantityLabel = new Label("x" + quantity);
                quantityLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
    
                // Handle item selection on click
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
    }
    
    private void selectItem(VBox itemBox, Item item) {
        // Remove highlight from previously selected item
        if (selectedItemBox != null) {
            selectedItemBox.setStyle("");
        }
    
        // Highlight the new selection
        selectedItemBox = itemBox;
        selectedItem = item;
        selectedItemBox.setStyle("-fx-border-color: blue; -fx-border-width: 2px;");
    
        System.out.println("Selected item: " + item.getItemName());
    }

    @FXML
    private void consumeItem() {
        System.out.println("Button clicked");

        if (selectedItem == null) {
            System.out.println("No item selected.");
            return;
        }

        // Check if the item is available in the inventory
        int quantity = inventory.getItems().getOrDefault(selectedItem, 0);
        if (quantity > 0) {
            // Apply item effects to pet stats
            pet.setHealth(Math.min(100, pet.getHealth() + selectedItem.getHealthAddOn()));
            pet.setHunger(Math.min(100, pet.getHunger() + selectedItem.getHungerAddOn()));
            pet.setSleepiness(Math.min(100, pet.getSleepiness() + selectedItem.getSleepAddOn()));
            pet.setHappiness(Math.min(100, pet.getHappiness() + selectedItem.getHappyAddOn()));

            // Consume the item
            inventory.removeItem(selectedItem, 1);
            System.out.println("Consumed 1 " + selectedItem.getItemName());
            System.out.println("Updated stats: Health=" + pet.getHealth() +
                            ", Hunger=" + pet.getHunger() +
                            ", Sleepiness=" + pet.getSleepiness() +
                            ", Happiness=" + pet.getHappiness());
        } else {
            System.out.println("No more " + selectedItem.getItemName() + " to consume.");
        }

        // Reset selection
        selectedItemBox = null;
        selectedItem = null;

        // Refresh inventory display and progress bars
        populateInventoryGrid();
        updateProgressBars();
    }


    
    public void switchToStore() throws IOException {
        Transistions.switchToStore();
    }

    public void switchToMain() throws IOException {
        Transistions.switchToMain();
    }
}
