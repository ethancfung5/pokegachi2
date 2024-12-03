package com.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;

public class InventoryTest {

    private Inventory inventory;
    private Item item1;
    private Item item2;
    private static String testStatus;

    @BeforeAll
    public static void setUpClass() {
        testStatus = "PASSED";
    }

    @BeforeEach
    public void setUp() {
        // Create items for testing
        item1 = new Item("Health Potion", 10, 5, 0, 0);
        item2 = new Item("Mana Potion", 5, 3, 0, 0);

        // Get inventory instance
        inventory = Inventory.getInstance();

    }

    @AfterEach
    public void tearDown(TestInfo testInfo) {
        System.out.printf("Test '%s' - Status: %s%n", testInfo.getDisplayName(), testStatus);
        inventory.clear(); // Clear inventory object
    }

    @AfterAll
    public static void tearDownClass() {
        System.out.println("Finish Inventory Test");
    }

    @Test
    public void testAddItem() {
        try {
            // Add item to inventory
            inventory.addItem(item1, 5);
            assertEquals(5, inventory.getItems().get(item1), "The quantity of Health Potion is not correct.");
            inventory.removeItem(item1, 5);
        } catch (AssertionError e) {
            testStatus = "FAILED";
            throw e;
        } catch (Exception e) {
            testStatus = "ERROR";
            throw e;
        }
    }

    @Test
    public void testRemoveItem() {
        try {
            // Add and remove item
            inventory.addItem(item1, 10);
            inventory.removeItem(item1, 5);
            assertEquals(5, inventory.getItems().get(item1), "The quantity after removal is incorrect.");
        } catch (AssertionError e) {
            testStatus = "FAILED";
            throw e;
        } catch (Exception e) {
            testStatus = "ERROR";
            throw e;
        }
    }

    @Test
    public void testRemoveItemZero() {
        try {
            // Add and remove all quantity
            inventory.addItem(item1, 5);
            inventory.removeItem(item1, 5);
            assertEquals(0, inventory.getItems().get(item1), "The quantity after removing all items should be 0.");
        } catch (AssertionError e) {
            testStatus = "FAILED";
            throw e;
        } catch (Exception e) {
            testStatus = "ERROR";
            throw e;
        }
    }

    @Test
    public void testGetItems() {
        try {
            // Add item and check if it's in the inventory
            inventory.addItem(item1, 5);
            assertTrue(inventory.getItems().containsKey(item1), "Inventory does not contain the added item.");
        } catch (AssertionError e) {
            testStatus = "FAILED";
            throw e;
        } catch (Exception e) {
            testStatus = "ERROR";
            throw e;
        }
    }

    @Test
    public void testSingletonInstance() {
        try {
            // Check that the singleton instance is consistent
            Inventory inventory2 = Inventory.getInstance();
            assertEquals(inventory, inventory2, "Inventory instances are not the same.");
        } catch (AssertionError e) {
            testStatus = "FAILED";
            throw e;
        } catch (Exception e) {
            testStatus = "ERROR";
            throw e;
        }
    }

    @Test
    public void testAddMultipleItems() {
        try {
            // Add multiple items
            inventory.addItem(item1, 5);
            inventory.addItem(item2, 3);

            // Check if quantities are correct
            assertEquals(5, inventory.getItems().get(item1), "Health Potion quantity is incorrect.");
            assertEquals(3, inventory.getItems().get(item2), "Mana Potion quantity is incorrect.");
        } catch (AssertionError e) {
            testStatus = "FAILED";
            throw e;
        } catch (Exception e) {
            testStatus = "ERROR";
            throw e;
        }
    }

   

    @Test
    public void testInventoryNull() {
        try {
            // Test with null item
            inventory.addItem(item1, 5);
            inventory.removeItem(item1, 5);
            inventory.removeItem(item2, 5); // Item not in inventory, should remain at 0
            assertEquals(null, inventory.getItems().get(item2), "Removing an item not in inventory should not affect it.");
        } catch (AssertionError e) {
            testStatus = "FAILED";
            throw e;
        } catch (Exception e) {
            testStatus = "ERROR";
            throw e;
        }
    }
}