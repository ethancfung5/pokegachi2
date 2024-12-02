package com.example;

import java.util.Objects;

public class Item {

    private String itemName;
    // private float itemPrice;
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

    /**
     * @return String
     */
    public String getItemName() {
        return this.itemName;
    }

    /**
     * @return int
     */
    // public float getItemPrice() {
    // return this.itemPrice;
    // }
    public int getHealthAddOn() {
        return this.healthAddOn;
    }

    /**
     * @return int
     */
    public int getSleepAddOn() {
        return this.sleepAddOn;
    }

    /**
     * @return int
     */
    public int getHungerAddOn() {
        return this.hungerAddOn;
    }

    /**
     * @return int
     */
    public int getHappyAddOn() {
        return this.happyAddOn;
    }

    /**
     * @return String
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
     * @param o
     * @return boolean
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
     * @return int
     */
    @Override
    public int hashCode() {
        return Objects.hash(itemName);
    }

}
