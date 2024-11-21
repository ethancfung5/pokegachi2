package com.example;

public class Player {
  private Pet pet;
  private Inventory inventory;
  private Timer timer;

  // Constructor
  public Player(Pet pet, Inventory inventory, Timer timer) {
    this.pet = pet;
    this.inventory = inventory;
    this.timer = timer;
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

  // toString Method
  @Override
  public String toString() {
    return "Player{" +
        "pet=" + pet +
        ", inventory=" + inventory +
        ", timer=" + timer +
        '}';
  }
}
