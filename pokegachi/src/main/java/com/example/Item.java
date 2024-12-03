package com.example;

import java.util.Objects;

/**
 * Represents an item in the game with various effects.
 * <p>
 * Each item gives effects to the pet's stats, such as health, sleep, hunger, and happiness.
 * The class also overrides {@code equals} and {@code hashCode}
 * 
 * @author Team 9
 * @version 1.0
 */
public class Item {

    private String itemName;
    // private float itemPrice;
    private int healthAddOn;
    private int sleepAddOn;
    private int hungerAddOn;
    private int happyAddOn;

    /**
     * Constructs an item with specified attributes.
     * 
     * @param itemName The name of the item.
     * @param health The health bonus provided by the item.
     * @param sleep The sleep bonus provided by the item.
     * @param hunger The hunger bonus provided by the item.
     * @param happy The happiness bonus provided by the item.
     */
    public Item(String itemName, int health, int sleep, int hunger, int happy) {
        this.itemName = itemName;
        this.healthAddOn = health;
        this.sleepAddOn = sleep;
        this.hungerAddOn = hunger;
        this.happyAddOn = happy;
    }

    /**
     * Gets the name of the item.
     * 
     * @return The name of the item.
     */
    public String getItemName() {
        return this.itemName;
    }

    /**
     * Gets the health bonus provided by the item.
     * 
     * @return The health bonus.
     */
    public int getHealthAddOn() {
        return this.healthAddOn;
    }

    /**
     * Gets the sleep bonus provided by the item.
     * 
     * @return The sleep bonus.
     */
    public int getSleepAddOn() {
        return this.sleepAddOn;
    }

    /**
     * Gets the hunger bonus provided by the item.
     * 
     * @return The hunger bonus.
     */
    public int getHungerAddOn() {
        return this.hungerAddOn;
    }

    /**
     * Gets the happiness bonus provided by the item.
     * 
     * @return The happiness bonus.
     */
    public int getHappyAddOn() {
        return this.happyAddOn;
    }

    /**
     * Provides a string representation of the item and its attributes.
     * 
     * @return A string containing the item's name and its effects on pet stats.
     */
    @Override
    public String toString() {
        return "Item{"
                + "\titemName=" + itemName + ",\n"
                + // "\titemPrice=" + itemPrice + ",\n" +
                "\thealthAddOn=" + healthAddOn + ", \n"
                + "\tsleepAddOn=" + sleepAddOn + ",\n"
                + "\thungerAddOn=" + hungerAddOn + ",\n"
                + "\thappyAddOn=" + happyAddOn + ",\n"
                + "}";
    }

    /**
     * Compares this item to another object for equality based on the item's name.
     * 
     * @param o The object to compare to.
     * @return {@code true} if the object is an {@code Item} with the same name; {@code false} otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Item item = (Item) o;
        return Objects.equals(itemName, item.itemName);
    }

    /**
     * Generates a hash code for the item based on its name.
     * 
     * @return The hash code for the item.
     */
    @Override
    public int hashCode() {
        return Objects.hash(itemName);
    }

}
