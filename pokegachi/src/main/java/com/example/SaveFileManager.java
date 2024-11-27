package com.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class SaveFileManager {

  /* */ private Player player;
  
  private static File saveFile;

  public SaveFileManager() {

  }
  public void writeSaveFile() throws IOException {
    String jsonString = player.toString();
    Files.write(saveFile.toPath(), jsonString.getBytes());
  }

  public void loadSaveFile(File file) throws IOException {
    saveFile = file;
    // Validate that the file is a .json file
    if (!file.exists()) {
      throw new IllegalArgumentException("File does not exist: " + file.getAbsolutePath());
    }
    if (!isJsonFile(file)) {
      throw new IllegalArgumentException("Invalid file type. Please provide a .json file.");
    }

    try {
      // Read JSON content from file
      String jsonContent = Files.readString(file.toPath());

      // Parse JSON using org.json.JSONObject
      JSONObject root = new JSONObject(jsonContent);
      JSONObject playerJson = root.getJSONObject("Player");

      // Parse the "Pet" object
      JSONObject petJson = playerJson.getJSONObject("Pet");
      Pet pet = Pet.getInstance(
          petJson.getString("name"),
          petJson.getString("species"),
          petJson.getInt("Evolution"),
          petJson.getBoolean("isDead"),
          petJson.getDouble("Health"),
          petJson.getDouble("Hunger"),
          petJson.getDouble("Sleepiness"),
          petJson.getDouble("Happiness"),
          petJson.getBoolean("resting"));

      // Parse the "Inventory" object
      JSONObject inventoryJson = playerJson.getJSONObject("Inventory");
      Inventory inventory = Inventory.getInstance();

      // Parse the "Items" array inside the Inventory JSON
      if (inventoryJson.has("Items")) {
        JSONArray itemsArray = inventoryJson.getJSONArray("Items");

        for (int i = 0; i < itemsArray.length(); i++) {
          JSONObject itemObject = itemsArray.getJSONObject(i);
          // Parse the item details

          JSONObject itemJson = null;

          // Find the key that is not "quantity"
          for (String key : itemObject.keySet()) {
            if (!key.equals("quantity")) {
              itemJson = itemObject.getJSONObject(key);
              break;
            }
          }

          if (itemJson != null) {
            Item item = new Item(
                itemJson.getString("itemName"),
                itemJson.getInt("healthAddOn"),
                itemJson.getInt("sleepAddOn"),
                itemJson.getInt("hungerAddOn"),
                itemJson.getInt("happyAddOn"));

            // Retrieve and add the item's quantity
            int quantity = itemObject.getInt("quantity");

            // Add the item and its quantity to the inventory
            inventory.addItem(item, quantity);
          } else {
            System.err.println("Item JSON not found in object: " + itemObject);
          }
        }
      }

      // Parse the "Timer" object
      JSONObject timerJson = playerJson.getJSONObject("Timer");
      Timer timer = Timer.getInstance(timerJson.getInt("Time"));

      // Parse the "Balance" object
      // JSONObject balanceJson = playerJson.getJSONObject("Balance");
      int balance = playerJson.getInt("Balance");
      System.out.println("---> PLAYER BALANCE IS: " + balance);
      // Create the Player object
      this.player = new Player();
      this.player.setBalance(balance);
      this.player.setPet(pet);
      this.player.setInventory(inventory);
      this.player.setTimer(timer);

      System.out.println("---> PLAYER BALANCE AFTER SET IS: " + Player.getInstance().getBalance());

    } catch (org.json.JSONException e) {
      throw new IllegalArgumentException("Invalid JSON format in file: " + file.getAbsolutePath(), e);
    }

  }

  // Return player class to save to the thing
  public Player getPlayer() {
    return player;
  }

  // Helper method to check if the file is a .json file
  private boolean isJsonFile(File file) {
    String fileName = file.getName();
    return fileName.endsWith(".json");
  }
}
