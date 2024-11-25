package com.example;

public class Pet {
  private String name;
  private String species;
  private int evolution;
  private int experience;
  private boolean isDead;
  private int health;
  private int hunger;
  private int sleepiness;
  private int happiness;
  private boolean resting;

  // Static instance
  private static Pet instance;

  // Private constructor
  private Pet(String name, String species, int evolution, int experience, boolean isDead,
      int health, int hunger, int sleepiness, int happiness, boolean resting) {
    this.name = name;
    this.species = species;
    this.evolution = evolution;
    this.experience = experience;
    this.isDead = isDead;
    this.health = health;
    this.hunger = hunger;
    this.sleepiness = sleepiness;
    this.happiness = happiness;
    this.resting = resting;
  }

  // Static method to get the single instance
  public static Pet getInstance(String name, String species, int evolution, int experience,
      boolean isDead, int health, int hunger, int sleepiness, int happiness, boolean resting) {
    if (instance == null) {
      instance = new Pet(name, species, evolution, experience, isDead, health, hunger, sleepiness, happiness, resting);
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

  public int getExperience() {
    return experience;
  }

  public boolean isDead() {
    return isDead;
  }

  public int getHealth() {
    return health;
  }

  public int getHunger() {
    return hunger;
  }

  public int getSleepiness() {
    return sleepiness;
  }

  public int getHappiness() {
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

  public void setExperience(int experience) {
    this.experience = experience;
  }

  public void setDead(boolean isDead) {
    this.isDead = isDead;
  }

  public void setHealth(int health) {
    this.health = health;
  }

  public void setHunger(int hunger) {
    this.hunger = hunger;
  }

  public void setSleepiness(int sleepiness) {
    this.sleepiness = sleepiness;
  }

  public void setHappiness(int happiness) {
    this.happiness = happiness;
  }

  public void setResting(boolean resting) {
    this.resting = resting;
  }

  // toString Method
  @Override
  public String toString() {
    return "Pet{\n" +
        "name=" + name + ",\n" +
        "\tspecies=" + species + ",\n" +
        "\tevolution=" + evolution + ",\n" +
        "\texperience=" + experience + ",\n" +
        "\tisDead=" + isDead + ",\n" +
        "\thealth=" + health + ",\n" +
        "\thunger=" + hunger + ",\n" +
        "\tsleepiness=" + sleepiness + ",\n" +
        "\thappiness=" + happiness + ",\n" +
        "\tresting=" + resting + ",\n" +
        "},\n";
  }
}
