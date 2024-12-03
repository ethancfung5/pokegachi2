package com.example;

/**
 * Represents a Player in the game, managing their pet, inventory, timer, and balance.
 * <p>
 * This class follows the Singleton design pattern, ensuring only one instance of a Player exists at any time.
 * The Player has a Pet, an Inventory, a PomodoroTimer, and a Balance to manage game-related activities.
 * 
 * @author Group 9
 * @version 1.0
 */
public class Player {

  /**
  * Inner class to manage the Player's balance using a Singleton design pattern.
  */
  public static class Balance {
    private int balance;
    private static Balance instance;

    /**
    * Private constructor to initialize the balance.
    */
    private Balance() {
      this.balance = 0;
    }

    /**
    * Retrieves the single instance of Balance, creating it if it does not exist.
    * 
    * @return The singleton instance of Balance.
    */
    public static Balance getInstance() {
      if (instance == null) {
        instance = new Balance();
      }
      return instance;
    }

    /**
    * Gets the current balance.
    * 
    * @return The player's current balance.
    */
    public int getBalance() {
      return this.balance;
    }

    /**
    * Updates the player's balance.
    * 
    * @param newBalance The new balance value.
    */
    public void setBalance(int newBalance) {
      this.balance = newBalance;
    }
  }

  private Pet pet;
  private Inventory inventory;
  private PomodoroTimer timer;
  private Balance balance;

  private static Player instance;

  /**
  * Private constructor to initialize the Player's components.
  */
  public Player() {
    this.pet = Pet.getInstance();
    this.inventory = Inventory.getInstance();
    this.timer = PomodoroTimer.getInstance();
    this.balance = Balance.getInstance();
  }

  
  /**
  * Retrieves the single instance of the Player, creating it if it does not exist.
  * 
  * @return The singleton instance of the Player.
  */
  public static Player getInstance() {
    if (instance == null) {
      instance = new Player();
    }
    return instance;
  }

  /**
  * Resets the Player instance, allowing a new one to be created.
  */
  public static void resetInstance() {
    instance = null;
  }

  /**
  * Gets the Player's Pet.
  * 
  * @return The Pet instance.
 */
  public Pet getPet() {
    return pet;
  }

  /**
  * Sets the Player's Pet.
  * 
  * @param pet The new Pet instance.
  */
  public void setPet(Pet pet) {
    this.pet = pet;
  }

  /**
  * Gets the Player's Inventory.
  * 
  * @return The Inventory instance.
  */
  public Inventory getInventory() {
    return inventory;
  }

  /**
  * Sets the Player's Inventory.
  * 
  * @param inventory The new Inventory instance.
  */
  public void setInventory(Inventory inventory) {
    this.inventory = inventory;
  }

  /**
  * Gets the Player's PomodoroTimer.
  * 
  * @return The PomodoroTimer instance.
  */
  public PomodoroTimer getTimer() {
    return timer;
  }

  /**
  * Sets the Player's PomodoroTimer.
  * 
  * @param timer The new PomodoroTimer instance.
  */
  public void setTimer(PomodoroTimer timer) {
    this.timer = timer;
  }

  /**
  * Gets the Player's current balance.
  * 
  * @return The balance value.
  */
  public int getBalance() {
    return this.balance.getBalance();
  }

  /**
  * Updates the Player's balance.
  * 
  * @param newBalance The new balance value.
  */
  public void setBalance(int newBalance) {
    this.balance.setBalance(newBalance);
  }

  /**
  * Returns a string representation of the Player, including their Pet, Inventory, Timer, and Balance.
  * 
  * @return A string describing the Player's attributes.
  */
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
