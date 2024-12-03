package com.example;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Manages save and load functionality for the game.
 * <p>
 * This class handles saving and loading game state, including player information,
 * inventory, pet status, and timer settings, to and from JSON files.
 * 
 * @author Group 9
 * @version 1.0
 */
public class SaveFileManager {

  private Player player;

  private static File saveFile;

  /**
  * Default constructor for the SaveFileManager.
  */
  public SaveFileManager() {

  }

  
  /**
  * Generates a JSON string representing the current game state.
  * 
  * @return A JSON string containing the player, pet, inventory, and timer information.
  */
  private String saveGameData() {
    Pet pet = Pet.getInstance();
    PomodoroTimer pomodoroTimer = PomodoroTimer.getInstance();
    List<Map.Entry<Item, Integer>> itemsList = Inventory.getInstance().getItems()
        .entrySet()
        .stream()
        .sorted(Map.Entry.comparingByKey(Comparator.comparing(Item::toString))) // Sort lexicographically by Item's
                                                                                // toString()
        .toList();

    return "{\n" +
        "    \"Player\": {\n" +
        "       \"Balance\":" + Player.getInstance().getBalance() + ",\n" +
        "        \"Pet\": {\n" +
        "            \"name\": \"" + pet.getName() + "\",\n" +
        "            \"species\": \"" + pet.getSpecies() + "\",\n" +
        "            \"Evolution\": " + pet.getEvolution() + ",\n" +
        "            \"isDead\": " + pet.isDead() + ",\n" +
        "            \"Health\": " + pet.getHealth() + ",\n" +
        "            \"Hunger\": " + pet.getHunger() + ",\n" +
        "            \"Sleepiness\": " + pet.getSleepiness() + ",\n" +
        "            \"Happiness\": " + pet.getHappiness() + ",\n" +
        "            \"resting\": " + pet.isResting() + "\n" +
        "        },\n" +
        "        \"Inventory\": {\n" +
        "            \"Items\": [\n" +
        "                {\n" +
        "                    \"Pizza\": {\n" +
        "                        \"healthAddOn\": 10,\n" +
        "                        \"sleepAddOn\": 0,\n" +
        "                        \"hungerAddOn\": 20,\n" +
        "                        \"happyAddOn\": 10,\n" +
        "                        \"itemName\": \"Pizza\",\n" +
        "                        \"itemPrice\": 5\n" +
        "                    },\n" +
        "                    \"quantity\":" + itemsList.get(3).getValue() + "\n" +
        "                },\n" +
        "                {\n" +
        "                    \"GoldenEgg\": {\n" +
        "                        \"healthAddOn\": 100,\n" +
        "                        \"sleepAddOn\": 100,\n" +
        "                        \"hungerAddOn\": 0,\n" +
        "                        \"happyAddOn\": 100,\n" +
        "                        \"itemName\": \"GoldenEgg\",\n" +
        "                        \"itemPrice\": 50\n" +
        "                    },\n" +
        "                    \"quantity\":" + itemsList.get(2).getValue() + "\n" +
        "                },\n" +
        "                {\n" +
        "                    \"Ramen\": {\n" +
        "                        \"healthAddOn\": 15,\n" +
        "                        \"sleepAddOn\": 0,\n" +
        "                        \"hungerAddOn\": 30,\n" +
        "                        \"happyAddOn\": 3,\n" +
        "                        \"itemName\": \"Ramen\",\n" +
        "                        \"itemPrice\": 5\n" +
        "                    },\n" +
        "                    \"quantity\":" + itemsList.get(4).getValue() + "\n" +
        "                },\n" +
        "                {\n" +
        "                    \"Coffee\": {\n" +
        "                        \"healthAddOn\": 5,\n" +
        "                        \"sleepAddOn\": 20,\n" +
        "                        \"hungerAddOn\": 10,\n" +
        "                        \"happyAddOn\": 3,\n" +
        "                        \"itemName\": \"Coffee\",\n" +
        "                        \"itemPrice\": 5\n" +
        "                    },\n" +
        "                    \"quantity\":" + itemsList.get(1).getValue() + "\n" +
        "                },\n" +
        "                {\n" +
        "                    \"WickedHat\": {\n" +
        "                        \"healthAddOn\": 0,\n" +
        "                        \"sleepAddOn\": 0,\n" +
        "                        \"hungerAddOn\": 0,\n" +
        "                        \"happyAddOn\": 25,\n" +
        "                        \"itemName\": \"WickedHat\",\n" +
        "                        \"itemPrice\": 5\n" +
        "                    },\n" +
        "                    \"quantity\":" + itemsList.get(5).getValue() + "\n" +
        "                },\n" +
        "                {\n" +
        "                    \"Ball\": {\n" +
        "                        \"healthAddOn\": 0,\n" +
        "                        \"sleepAddOn\": 0,\n" +
        "                        \"hungerAddOn\": 0,\n" +
        "                        \"happyAddOn\": 25,\n" +
        "                        \"itemName\": \"Ball\",\n" +
        "                        \"itemPrice\": 5\n" +
        "                    },\n" +
        "                    \"quantity\":" + itemsList.get(0).getValue() + "\n" +
        "                }\n" +
        "            ]\n" +
        "        },\n" +
        "        \"Timer\": {\n" +
        "            \"playCooldown\": " + pomodoroTimer.getPlayCooldown() + ",\n" +
        "            \"vetCooldown\": " + pomodoroTimer.getVetCooldown() + ",\n" +
        "            \"exerciseCooldown\": " + pomodoroTimer.getExerciseCooldown() + ",\n" +
        "            \"Break\": " + pomodoroTimer.isBreaking() + ",\n" +
        "            \"Time\": " + pomodoroTimer.getTime() + "\n" +
        "        }\n" +
        "    }\n" +
        "}";
  }

  /**
  * Writes the current game state to the save file.
  * 
  * @throws IOException If an I/O error occurs while writing to the file.
  */
  public void writeSaveFile() throws IOException {
    String jsonString = saveGameData();
    Files.write(saveFile.toPath(), jsonString.getBytes());
  }

  /**
  * Loads the game state from the provided save file.
  * 
  * @param file The file to load the game state from.
  * @throws IOException If an I/O error occurs or if the file format is invalid.
  */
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
      Pet.getInstance().resetInstance();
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

        // Create a list to hold items and their quantities
        List<Map.Entry<Item, Integer>> itemEntries = new ArrayList<>();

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
          System.out.println(itemJson.getString("itemName"));
          if (itemJson != null) {
            Item item = new Item(
                itemJson.getString("itemName"),
                // itemJson.getInt("itemPrice"),
                itemJson.getInt("healthAddOn"),
                itemJson.getInt("sleepAddOn"),
                itemJson.getInt("hungerAddOn"),
                itemJson.getInt("happyAddOn"));

            // Retrieve the item's quantity
            int quantity = itemObject.getInt("quantity");

            // Add the item and its quantity to the list
            itemEntries.add(Map.entry(item, quantity));
          } else {
            System.err.println("Item JSON not found in object: " + itemObject);
          }
        }

        // Sort the items lexicographically by the item's name
        itemEntries.sort(Comparator.comparing(entry -> entry.getKey().getItemName()));
        // Add the sorted items to the inventory
        for (Map.Entry<Item, Integer> entry : itemEntries) {
          System.out.println(entry.getKey());
          System.out.println(entry.getValue());
          inventory.addItem(entry.getKey(), entry.getValue());
        }
      }

      // Parse the "Timer" object
      JSONObject timerJson = playerJson.getJSONObject("Timer");
      PomodoroTimer timer = PomodoroTimer.getInstance(timerJson.getInt("Time"), timerJson.getBoolean("Break"));
      timer.setPlayCooldown(timerJson.getInt("playCooldown"));
      timer.setVetCooldown(timerJson.getInt("vetCooldown"));
      timer.setExerciseCooldown(timerJson.getInt("exerciseCooldown"));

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

  /**
  * Retrieves the current player object.
  * 
  * @return The player object representing the current game state.
  */
  public Player getPlayer() {
    return player;
  }

  /**
  * Checks if the provided file is a JSON file.
  * 
  * @param file The file to check.
  * @return True if the file has a .json extension; false otherwise.
  */
  private boolean isJsonFile(File file) {
    String fileName = file.getName();
    return fileName.endsWith(".json");
  }
}
