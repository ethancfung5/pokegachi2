package com.example;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
  private static Inventory instance; // Singleton instance
  private int balance;

  // Dictionary to store Items and their quantities
  private Map<Item, Integer> items;

  // Private constructor to restrict instantiation
  private Inventory(int balance) {
    this.balance = balance;
    this.items = new HashMap<>();
  }

  private Inventory(Map<Item, Integer> items, int balance) {
    this.balance = balance;
    this.items = items;
  }

  // Public method to provide access to the singleton instance
  public static synchronized Inventory getInstance(int balance) {
    if (instance == null) {
      instance = new Inventory(balance);
    }
    return instance;
  }
  public static Inventory getInstance() {
    if (instance == null) {
      return null;
    }
    return instance;
  }

  public static synchronized Inventory getInstance(Map<Item, Integer> items, int balance) {
    if (instance == null) {
      instance = new Inventory(items, balance);
    }
    return instance;
  }

  public int getBalance() {
    return balance;
  }

  public Map<Item, Integer> getItems() {
    return items;
  }

  public void setBalance(int balance) {
    this.balance = balance;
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
        items.remove(item); // Remove the item if quantity is zero or less
      } else {
        items.put(item, currentQuantity - quantity);
      }
    }
  }

  // toString Method
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Inventory{")
        .append("balance=").append(balance)
        .append(", items=[");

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