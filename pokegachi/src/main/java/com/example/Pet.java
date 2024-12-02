package com.example;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Pet {
  private String name;
  private String species;
  private int evolution;
  private boolean isDead;
  private double health;
  private double hunger;
  private double sleepiness;
  private double happiness;
  private boolean resting;
  private ScheduledExecutorService gameTickExecutor;

  // Static instance
  private static Pet instance;

  // Private constructor
  private Pet(String name, String species, int evolution, boolean isDead,
      double health, double hunger, double sleepiness, double happiness, boolean resting) {
    this.name = name;
    this.species = species;
    this.evolution = evolution;
    this.isDead = isDead;
    this.health = health;
    this.hunger = hunger;
    this.sleepiness = sleepiness;
    this.happiness = happiness;
    this.resting = resting;
    // startGameTickTimer();
  }

  
  /** 
   * @param name
   * @param species
   * @param evolution
   * @param isDead
   * @param health
   * @param hunger
   * @param sleepiness
   * @param happiness
   * @param resting
   * @return Pet
   */
  // Static method to get the single instance
  public static Pet getInstance(String name, String species, int evolution,
      boolean isDead, double health, double hunger, double sleepiness, double happiness, boolean resting) {
    if (instance == null) {
      instance = new Pet(name, species, evolution, isDead, health, hunger, sleepiness, happiness, resting);
    }
    return instance;
  }

  public static Pet getInstance() {
    if (instance == null) {
      return null;
    }
    return instance;
  }

  // Optionally, add a method to reset or clear the instance
  public static void resetInstance() {
    instance = null;
  }

  // Getters
  public String getName() {
    return name;
  }

  public String getSpecies() {
    return species;
  }

  public int getEvolution() {
    return evolution;
  }

  public boolean isDead() {
    return isDead;
  }

  public double getHealth() {
    return health;
  }

  public double getHunger() {
    return hunger;
  }

  public double getSleepiness() {
    return sleepiness;
  }

  public double getHappiness() {
    return happiness;
  }

  public boolean isResting() {
    return resting;
  }

  // Setters
  public void setName(String name) {
    this.name = name;
  }

  public void setSpecies(String species) {
    this.species = species;
  }

  public void setEvolution(int evolution) {
    this.evolution = evolution;
  }

  public void setDead(boolean isDead) {
    this.isDead = isDead;
  }

  public void setHealth(double health) {
    this.health = health;
  }

  public void setHunger(double hunger) {
    this.hunger = hunger;
  }

  public void setSleepiness(double sleepiness) {
    this.sleepiness = sleepiness;
  }

  public void setHappiness(double happiness) {
    this.happiness = happiness;
  }

  public void setResting(boolean resting) {
    this.resting = resting;
  }

  public ScheduledExecutorService getGameTickExecutor() {
    return gameTickExecutor;
  }

  // toString Method
  @Override
  public String toString() {
    return "Pet{\n" +
        "name=" + name + ",\n" +
        "\tspecies=" + species + ",\n" +
        "\tevolution=" + evolution + ",\n" +
        "\tisDead=" + isDead + ",\n" +
        "\thealth=" + health + ",\n" +
        "\thunger=" + hunger + ",\n" +
        "\tsleepiness=" + sleepiness + ",\n" +
        "\thappiness=" + happiness + ",\n" +
        "\tresting=" + resting + ",\n" +
        "},\n";
  }

  public void startGameTickTimer() {
    if (gameTickExecutor != null) {
      return;
    }

    gameTickExecutor = Executors.newScheduledThreadPool(1);
    gameTickExecutor.scheduleAtFixedRate(() -> {
      try {
        updateAttributes();
      } catch (Exception e) {
        e.printStackTrace();
      }
    }, 0, 1, TimeUnit.SECONDS); // Run every 1 minute
  }

  private void stopGameTickTimer() {
    if (gameTickExecutor != null && !gameTickExecutor.isShutdown()) {
      gameTickExecutor.shutdown(); // Initiates an orderly shutdown
    }
  }

  // Logic to update pet's attributes
  private void updateAttributes() {
    if (isDead)
      return;

    if (this.getSpecies().equals("Chad")) {
      happiness -= 0.03;
    } else if (this.getSpecies().equals("Bulb")) {
      hunger -= 0.03;
    } else if (this.getSpecies().equals("Squirt") && this.isResting() == false) {
      sleepiness -= 0.03;
    }
    // Decrease hunger, sleepiness, and happiness over time
    if (hunger > 0 && happiness > 0) {
      hunger -= 0.03; // Increases hunger (caps at 100)
      happiness -= 0.03; // Decreases happiness (minimum 0)
    }
    if (resting == true && sleepiness < 100) {
      sleepiness += .07;
    } else if (resting == false && sleepiness > 0) {
      sleepiness -= .33; // (1/7200)
    }
    // if their hunger and happiness is 0, decrease over time
    if (hunger <= 0) {
      hunger = 0;
      health -= 0.05;
    }
    if (happiness <= 0) {
      happiness = 0;
      health -= 0.05;

    }
    if (sleepiness <= 0) {
      sleepiness = 0;
      health -= 0.05;
    }

    // Check if pet is dead
    if (health <= 0) {
      isDead = true;
      System.out.println(name + " has died!");
    }

  }
}
