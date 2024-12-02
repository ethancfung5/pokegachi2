package com.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

public class ItemTest {

  private Item item;
  private static String name;
  private static int health;
  private static int sleep;
  private static int hunger;
  private static int happy;
  private static String testStatus; // Variable to store overall test status

  @BeforeAll
  public static void setUpClass() {
    name = "Health Potion";
    health = 10;
    sleep = 5;
    hunger = 0;
    happy = 0;
    testStatus = "PASSED";
  }

  @BeforeEach
  public void setUp() {
    // Initialize the Item object before each test
    item = new Item(name, health, sleep, hunger, happy);
  }

  
  /** 
   * @param testInfo
   */
  @AfterEach
  public void tearDown(TestInfo testInfo) {
    System.out.printf("Test '%s' - Status: %s%n", testInfo.getDisplayName(), testStatus);
    // Instance-level cleanup after each test
    item = null; // Clear the item object
  }

  @AfterAll
  public static void tearDownClass() {
    // Class-level cleanup after all tests have been executed
    System.out.println("Finish Item Test");
  }

  @Test
  public void testGetItemName() {
    try {
      // Expected item name
      String expectedName = "Health Potion";
      String actualName = item.getItemName();
      assertEquals(expectedName, actualName, "The item name is not correct.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  // @Test
  // public void testGetItemPrice() {
  // try {
  // // Initially, itemPrice is 0.0, as it is not set in the constructor
  // float expectedPrice = 0.0f;
  // float actualPrice = item.getItemPrice();
  // assertEquals(expectedPrice, actualPrice, "The item price should initially be
  // 0.0.");
  // } catch (AssertionError e) {
  // testStatus = "FAILED";
  // throw e;
  // } catch (Exception e) {
  // testStatus = "ERROR";
  // throw e;
  // }
  // }

  @Test
  public void testGetHealthAddOn() {
    try {
      int expectedHealthAddOn = 10;
      int actualHealthAddOn = item.getHealthAddOn();
      assertEquals(expectedHealthAddOn, actualHealthAddOn, "The health add-on value is incorrect.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetSleepAddOn() {
    try {
      int expectedSleepAddOn = 5;
      int actualSleepAddOn = item.getSleepAddOn();
      assertEquals(expectedSleepAddOn, actualSleepAddOn, "The sleep add-on value is incorrect.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetHungerAddOn() {
    try {
      int expectedHungerAddOn = 0;
      int actualHungerAddOn = item.getHungerAddOn();
      assertEquals(expectedHungerAddOn, actualHungerAddOn, "The hunger add-on value is incorrect.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetHappyAddOn() {
    try {
      int expectedHappyAddOn = 0;
      int actualHappyAddOn = item.getHappyAddOn();
      assertEquals(expectedHappyAddOn, actualHappyAddOn, "The happy add-on value is incorrect.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testItemEqual() {
    try {
      Item newItem = new Item(name, health, sleep, hunger, happy);
      boolean isEqual = this.item.equals(newItem);
      assertTrue(isEqual, "Items equal test failed.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testItemEquivalence() {
    try {
      Item newItem = new Item(name, health, sleep, hunger, happy);
      assertEquals(item, newItem, "Items equivalence test failed.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testItemNull() {
    try {
      boolean isEqual = this.item.equals(null);
      assertTrue(!isEqual, "Items null test failed.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testItemNotEqual() {
    try {
      Item newItem = new Item(name + "Hi", health + 1, sleep + 1, hunger + 1, happy + 1);
      assertNotEquals(item, newItem, "Item not equal test failed.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testItemToString() {
    try {
      String str = "Item{" +
          "\titemName=" + name + ",\n" +
          // "\titemPrice=" + itemPrice + ",\n" +
          "\thealthAddOn=" + health + ", \n" +
          "\tsleepAddOn=" + sleep + ",\n" +
          "\thungerAddOn=" + hunger + ",\n" +
          "\thappyAddOn=" + happy + ",\n" +
          "}";
      assertEquals(str, item.toString());
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

}
