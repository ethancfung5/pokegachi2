package com.example;

public class Player {

  private static class Balance {
    private int balance;
    private static Balance instance;

    private Balance() {
      this.balance = 0;
    }

    public static Balance getInstance() {
      if (instance == null) {
        instance = new Balance();
      }
      return instance;
    }

    public int getBalance() {
      return this.balance;
    }

    public void setBalance(int newBalance) {
      this.balance = newBalance;
    }
  }

  private Pet pet;
  private Inventory inventory;
  private PomodoroTimer timer;
  private Balance balance;

  private static Player instance;

  // Constructor
  public Player() {
    this.pet = pet.getInstance();
    this.inventory = inventory.getInstance();
    this.timer = timer.getInstance();
    this.balance = balance.getInstance();
  }

  
  /** 
   * @return Player
   */
  // Static method to get the single instance
  public static Player getInstance() {
    if (instance == null) {
      instance = new Player();
    }
    return instance;
  }

  public static void resetInstance() {
    instance = null;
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
  public PomodoroTimer getTimer() {
    return timer;
  }

  // Setter for timer
  public void setTimer(PomodoroTimer timer) {
    this.timer = timer;
  }

  public int getBalance() {
    return this.balance.getBalance();
  }

  public void setBalance(int newBalance) {
    this.balance.setBalance(newBalance);
  }

  // toString Method
  @Override
  public String toString() {
    String playerStr = "Player{\n" +
        "\tpet=" + pet + ",\n" +
        "\tinventory=" + inventory + "\n" +
        "\ttimer=" + timer + "\n" +
        "\tbalance=" + this.balance.getBalance() + "\n" +
        "},\n";
    return playerStr;
  }
}
