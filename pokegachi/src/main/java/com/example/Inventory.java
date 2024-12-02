package com.example;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
  private static Inventory instance; // Singleton instance

  // Dictionary to store Items and their quantities
  private Map<Item, Integer> items;

  // Private constructor to restrict instantiation
  private Inventory() {
    this.items = new HashMap<>();
  }

  private Inventory(Map<Item, Integer> items) {
    this.items = items;
  }

  
  /** 
   * @return Inventory
   */
  // Public method to provide access to the singleton instance
  public static Inventory getInstance() {
    if (instance == null) {
      instance = new Inventory();
    }
    return instance;
  }

  
  /** 
   * @param items
   * @return Inventory
   */
  public static synchronized Inventory getInstance(Map<Item, Integer> items) {
    if (instance == null) {
      instance = new Inventory(items);
    }
    return instance;
  }

  
  /** 
   * @return Map<Item, Integer>
   */
  public Map<Item, Integer> getItems() {
    return items;
  }

  // Add an item to the inventory
  public void addItem(Item item, int quantity) {
    if (items.containsKey(item)) {
      items.put(item, items.get(item) + quantity);
    } else {
      items.put(item, quantity);
    }
  }

  // Remove an item from the inventory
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

  // toString Method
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