package com.example;

public class Item {
  private String itemName;
  private float itemPrice;
  private int healthAddOn;
  private int sleepAddOn;
  private int hungerAddOn;
  private int happyAddOn;

  public Item(String itemName, int health, int sleep, int hunger, int happy) {
    this.itemName = itemName;
    this.healthAddOn = health;
    this.sleepAddOn = sleep;
    this.hungerAddOn = hunger;
    this.happyAddOn = happy;
  }

  public String getItemName() {
    return this.itemName;
  }

  public float getItemPrice() {
    return this.itemPrice;
  }

  public int getHealthAddOn() {
    return this.healthAddOn;
  }

  public int getSleepAddOn() {
    return this.sleepAddOn;
  }

  public int getHungerAddOn() {
    return this.hungerAddOn;
  }

  public int getHappyAddOn() {
    return this.happyAddOn;
  }

  @Override
  public String toString() {
    return "Item{" +
        "\titemName=" + itemName + ",\n" +
        "\titemPrice=" + itemPrice + ",\n" +
        "\thealthAddOn=" + healthAddOn + ", \n" +
        "\tsleepAddOn=" + sleepAddOn + ",\n" +
        "\thungerAddOn=" + hungerAddOn + ",\n" +
        "\thappyAddOn=" + happyAddOn + ",\n" +
        "}";
  }

}
