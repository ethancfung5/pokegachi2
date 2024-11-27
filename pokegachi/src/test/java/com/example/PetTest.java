package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PetTest {
  private static Pet pet;

  // Runs once before all tests
  @BeforeAll
  public static void setUpClass() {
    System.out.println("BeforeAll: Setting up shared resources.");
    // No shared resource setup needed in this case, but it's here for consistency.
  }

  // Runs once after all tests
  @AfterAll
  public static void tearDownClass() {
    System.out.println("AfterAll: Cleaning up shared resources.");
    // Ensure the Pet singleton is reset for other tests.
    Pet.resetInstance();
  }

  // Runs before each test
  @BeforeEach
  public void setUp() {
    System.out.println("BeforeEach: Initializing test-specific setup.");
    // Ensure the singleton is reset before each test to avoid interference.
    Pet.resetInstance();
    // Create a new instance for testing.
    pet = Pet.getInstance("Alex", "Human", 1, 50, false, 68, 54, 75, 12, false);
  }

  // Runs after each test
  @AfterEach
  public void tearDown() {
    System.out.println("AfterEach: Cleaning up test-specific setup.");
    // Reset the singleton instance to avoid side effects between tests.
    Pet.resetInstance();
  }

  @Test
  public void testPetName() {
    String expectName = "Alex";
    String actualName = pet.getName();
    assertEquals(expectName, actualName, "Pet name does not match the expected value");
  }

}
