package com.example;

import java.util.HashMap;
import java.util.Map;


/**
 * Represents a singleton inventory system to manage items and their quantities in the game.
 * <p>
 * The {@code Inventory} class uses a singleton pattern to ensure that only one instance of
 * the inventory exists throughout the application. It supports adding, removing, and querying
 * items with their quantities.
 * 
 * @author Group 9
 * @version 1.0
 */

public class Inventory {
  private static Inventory instance; // Singleton instance

  // Dictionary to store Items and their quantities
  private Map<Item, Integer> items;

  // Private constructor to restrict instantiation
  private Inventory() {
    this.items = new HashMap<>();
  }
  public void clear() {
    this.items = new HashMap<>();
  }

  /**
     * Private constructor to initialize the inventory with a predefined set of items.
     * 
     * @param items A map of items and their quantities to initialize the inventory.
     */
  private Inventory(Map<Item, Integer> items) {
    this.items = items;
  }

  
  /**
     * Provides access to the singleton instance of the inventory.
     * If no instance exists, it creates one with an empty set of items.
     * 
     * @return The singleton {@code Inventory} instance.
     */
  public static Inventory getInstance() {
    if (instance == null) {
      instance = new Inventory();
    }
    return instance;
  }

  
  /**
     * Provides access to the singleton instance of the inventory, allowing initialization
     * with a predefined set of items. If no instance exists, it creates one with the provided
     * items.
     * 
     * @param items A map of items and their quantities to initialize the inventory.
     * @return The singleton {@code Inventory} instance.
     */
  public static synchronized Inventory getInstance(Map<Item, Integer> items) {
    if (instance == null) {
      instance = new Inventory(items);
    }
    return instance;
  }

  
  /**
     * Retrieves the map of items in the inventory along with their quantities.
     * 
     * @return A map containing items as keys and their quantities as values.
     */
  public Map<Item, Integer> getItems() {
    return items;
  }

  /**
     * Adds an item to the inventory with the specified quantity. If the item already exists,
     * its quantity is increased.
     * 
     * @param item The item to add to the inventory.
     * @param quantity The quantity of the item to add.
     */
  public void addItem(Item item, int quantity) {
    if (items.containsKey(item)) {
      System.out.println(item);
      System.out.println(String.valueOf(quantity));
      items.put(item, items.get(item) + quantity);
    } else {
      items.put(item, quantity);
    }
  }

  /**
     * Removes a specified quantity of an item from the inventory. If the quantity to remove
     * exceeds or equals the current quantity, the item is set to a quantity of zero but remains
     * in the inventory.
     * 
     * @param item The item to remove from the inventory.
     * @param quantity The quantity of the item to remove.
     */
  public void removeItem(Item item, int quantity) {
    if (items.containsKey(item)) {
      int currentQuantity = items.get(item);
      if (currentQuantity <= quantity) {
        // Set quantity to 0 instead of removing the item
        items.put(item, 0); // Ensure the item remains in the inventory
      } else {
        items.put(item, currentQuantity - quantity); // Decrease the quantity
      }
    }
  }

  /**
     * Provides a string representation of the inventory, listing all items and their quantities.
     * 
     * @return A string representation of the inventory.
     */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Inventory{")
        .append("items=[");

    for (Map.Entry<Item, Integer> entry : items.entrySet()) {
      sb.append("{Item=").append(entry.getKey().toString())
          .append(", Quantity=").append(entry.getValue())
          .append("}, ");
    }

    if (!items.isEmpty()) {
      sb.setLength(sb.length() - 2); // Remove trailing comma and space
    }

    sb.append("]}");
    return sb.toString();
  }
}