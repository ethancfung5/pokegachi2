package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

public class PetTest {
  private static Pet pet;
  private static String name;
  private static String species;
  private static int evolution;
  private static int experience;
  private static boolean isDead;
  private static int health;
  private static int hunger;
  private static int sleepiness;
  private static int happiness;
  private static boolean resting;
  private static String testStatus;

  // Runs once before all tests
  @BeforeAll
  public static void setUpClass() {
    name = "Alex";
    species = "Human";
    evolution = 1;
    experience = 50;
    isDead = false;
    health = 68;
    hunger = 43;
    sleepiness = 84;
    resting = false;

    testStatus = "PASSED"; // Assume test passes unless updated during execution
    // System.out.println("BeforeAll: Setting up shared resources.");
    // No shared resource setup needed in this case, but it's here for consistency.
  }

  // Runs once after all tests
  @AfterAll
  public static void tearDownClass() {
    // System.out.println("AfterAll: Cleaning up shared resources.");
    // Ensure the Pet singleton is reset for other tests.
    Pet.resetInstance();
    System.out.println("Finish Pet Test");

  }

  // Runs before each test
  @BeforeEach
  public void setUp() {
    // System.out.println("BeforeEach: Initializing test-specific setup.");
    // Ensure the singleton is reset before each test to avoid interference.
    Pet.resetInstance();
    // Create a new instance for testing.
    pet = Pet.getInstance(name, species, evolution, experience, isDead, health, hunger, sleepiness, happiness, resting);
  }

  // Runs after each test
  @AfterEach
  public void tearDown(TestInfo testInfo) {
    System.out.printf("Test '%s' - Status: %s%n", testInfo.getDisplayName(), testStatus);
    // System.out.println("AfterEach: Cleaning up test-specific setup.");
    // Reset the singleton instance to avoid side effects between tests.
    Pet.resetInstance();
  }

  @Test
  public void testGetInstance() {
    try {
      Pet expectedInstance = pet; // The singleton instance created in setUp()
      Pet actualInstance = Pet.getInstance(); // Should return the same instance
      assertEquals(expectedInstance, actualInstance,
          "The getInstance method did not return the correct singleton instance.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testResetInstance() {
    try {
      Pet.resetInstance(); // Clear the singleton instance
      Pet actualInstance = Pet.getInstance(); // Should return null after reset
      assertEquals(null, actualInstance, "The resetInstance method did not clear the singleton instance correctly.");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetPetName() {
    try {
      String expectedName = name;
      String actualName = pet.getName();
      assertEquals(expectedName, actualName, "The pet name does not match the expected value.");
    } catch (AssertionError e) {
      testStatus = "FAILED"; // Update test status if an assertion fails
      throw e; // Re-throw to ensure the test failure is logged by JUnit
    } catch (Exception e) {
      testStatus = "ERROR"; // Update status if an exception occurs
      throw e;
    }
  }

  @Test
  public void testSetPetName() {
    try {
      String expectName = "Thomas";
      pet.setName(expectName);
      String actualName = pet.getName();
      assertEquals(expectName, actualName, "Pet name does not match the expected value");

    } catch (AssertionError e) {
      testStatus = "FAILED"; // Update test status if an assertion fails
      throw e; // Re-throw to ensure the test failure is logged by JUnit
    } catch (Exception e) {
      testStatus = "ERROR"; // Update status if an exception occurs
      throw e;
    }
  }

  @Test
  public void testGetPetSpecies() {
    try {
      String expectSpecies = species;
      String actualSpecies = pet.getSpecies();
      assertEquals(expectSpecies, actualSpecies, "Pet species does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testSetPetSpecies() {
    try {
      String expectSpecies = "Alien";
      pet.setSpecies(expectSpecies);
      String actualSpecies = pet.getSpecies();
      assertEquals(expectSpecies, actualSpecies, "Pet species does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetPetEvolution() {
    try {
      int expectedEvolution = evolution;
      int actualEvolution = pet.getEvolution();
      assertEquals(expectedEvolution, actualEvolution, "Pet evolution does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testSetPetEvolution() {
    try {
      int expectedEvolution = 3;
      pet.setEvolution(expectedEvolution);
      int actualEvolution = pet.getEvolution();
      assertEquals(expectedEvolution, actualEvolution, "Pet evolution does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetPetExperience() {
    try {
      int expectedExperience = experience;
      int actualExperience = pet.getExperience();
      assertEquals(expectedExperience, actualExperience, "Pet experience does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testSetPetExperience() {
    try {
      int expectedExperience = 100;
      pet.setExperience(expectedExperience);
      int actualExperience = pet.getExperience();
      assertEquals(expectedExperience, actualExperience, "Pet experience does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetPetIsDead() {
    try {
      boolean expectedIsDead = isDead;
      boolean actualIsDead = pet.isDead();
      assertEquals(expectedIsDead, actualIsDead, "Pet experience does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testSetPetIsDead() {
    try {
      boolean expectedIsDead = !isDead;
      pet.setDead(expectedIsDead);
      boolean actualIsDead = pet.isDead();
      assertEquals(expectedIsDead, actualIsDead, "Pet experience does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetPetHealth() {
    try {
      int expectedHealth = health;
      int actualHealth = pet.getHealth();
      assertEquals(expectedHealth, actualHealth, "Pet health does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testSetPetHealth() {
    try {
      int expectedHealth = 90;
      pet.setHealth(expectedHealth);
      int actualHealth = pet.getHealth();
      assertEquals(expectedHealth, actualHealth, "Pet health does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetPetHunger() {
    try {
      int expectedHunger = hunger;
      int actualHunger = pet.getHunger();
      assertEquals(expectedHunger, actualHunger, "Pet hunger does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testSetPetHunger() {
    try {
      int expectedHunger = 30;
      pet.setHunger(expectedHunger);
      int actualHunger = pet.getHunger();
      assertEquals(expectedHunger, actualHunger, "Pet hunger does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetPetSleepiness() {
    try {
      int expectedSleepiness = sleepiness;
      int actualSleepiness = pet.getSleepiness();
      assertEquals(expectedSleepiness, actualSleepiness, "Pet sleepiness does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testSetPetSleepiness() {
    try {
      int expectedSleepiness = 40;
      pet.setSleepiness(expectedSleepiness);
      int actualSleepiness = pet.getSleepiness();
      assertEquals(expectedSleepiness, actualSleepiness, "Pet sleepiness does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetPetHappiness() {
    try {
      int expectedHappiness = happiness;
      int actualHappiness = pet.getHappiness();
      assertEquals(expectedHappiness, actualHappiness, "Pet happiness does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testSetPetHappiness() {
    try {
      int expectedHappiness = 95;
      pet.setHappiness(expectedHappiness);
      int actualHappiness = pet.getHappiness();
      assertEquals(expectedHappiness, actualHappiness, "Pet happiness does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testGetPetResting() {
    try {
      boolean expectedResting = resting;
      boolean actualResting = pet.isResting();
      assertEquals(expectedResting, actualResting, "Pet resting state does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testSetPetResting() {
    try {
      boolean expectedResting = true;
      pet.setResting(expectedResting);
      boolean actualResting = pet.isResting();
      assertEquals(expectedResting, actualResting, "Pet resting state does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

  @Test
  public void testToString() {
    try {
      String expectedString = "Pet{\n" +
          "name=" + pet.getName() + ",\n" +
          "\tspecies=" + pet.getSpecies() + ",\n" +
          "\tevolution=" + pet.getEvolution() + ",\n" +
          "\texperience=" + pet.getExperience() + ",\n" +
          "\tisDead=" + pet.isDead() + ",\n" +
          "\thealth=" + pet.getHealth() + ",\n" +
          "\thunger=" + pet.getHunger() + ",\n" +
          "\tsleepiness=" + pet.getSleepiness() + ",\n" +
          "\thappiness=" + pet.getHappiness() + ",\n" +
          "\tresting=" + pet.isResting() + ",\n" +
          "},\n";
      String actualString = pet.toString();
      assertEquals(expectedString, actualString, "toString output does not match the expected value");
    } catch (AssertionError e) {
      testStatus = "FAILED";
      throw e;
    } catch (Exception e) {
      testStatus = "ERROR";
      throw e;
    }
  }

}
