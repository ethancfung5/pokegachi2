package com.example;

public class Player {
  private Pet pet;
  private Inventory inventory;
  private Timer timer;
  private int balance;

  private static Player instance;
  // Constructor
  public Player() {
    this.pet = pet.getInstance();
    this.inventory = inventory.getInstance();
    this.timer = timer.getInstance();
    this.balance = 0;
  }

  // Static method to get the single instance
  public static Player getInstance() {
    if (instance == null) {
      instance = new Player();
    }
    return instance;
  }

  // Getter for pet
  public Pet getPet() {
    return pet;
  }

  // Setter for pet
  public void setPet(Pet pet) {
    this.pet = pet;
  }

  // Getter for inventory
  public Inventory getInventory() {
    return inventory;
  }

  // Setter for inventory
  public void setInventory(Inventory inventory) {
    this.inventory = inventory;
  }

  // Getter for timer
  public Timer getTimer() {
    return timer;
  }

  // Setter for timer
  public void setTimer(Timer timer) {
    this.timer = timer;
  }

  public int getBalance() {
    return this.balance;
  }

  public void setBalance(int newBalance) {
    this.balance = newBalance;
  }

  // toString Method
  @Override
  public String toString() {
    String playerStr = 
      "Player{\n" +
        "\tpet=" + pet + ",\n" +
        "\tinventory=" + inventory + "\n" +
        "\ttimer=" + timer + "\n" +
        "\tbalance=" + this.balance + "\n" +
      "},\n";
    return playerStr;
  }
}
