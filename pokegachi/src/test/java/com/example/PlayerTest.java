package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private Player player;
    private Player.Balance balance;

    @BeforeEach
    public void setUp() {
        // Reset the Player instance before each test to ensure clean state
        Player.resetInstance();
        player = Player.getInstance();
    }

    @Test
    public void testPlayerSingleton() {
        // Test Singleton property of Player
        Player anotherPlayer = Player.getInstance();
        assertSame(player, anotherPlayer, "Player instances should be the same");
    }

    @Test
    public void testBalanceSingleton() {
        // Test Singleton property of Balance inside Player
        int initialBalance = player.getBalance();  // Get the initial balance using the public method
        Player.Balance balance = Player.Balance.getInstance();  // Get the Singleton instance of Balance
    
        // Use the getBalance method of Player to verify that Balance is correctly initialized
        assertEquals(initialBalance, balance.getBalance(), "Balance should be the same for Player and Balance singleton");
    }

    @Test
    public void testPetInstance() {
        // Assuming Pet implements Singleton properly
        Pet pet = player.getPet();
        assertNotNull(pet, "Pet should not be null");
    }

    @Test
    public void testInventoryInstance() {
        // Assuming Inventory implements Singleton properly
        Inventory inventory = player.getInventory();
        assertNotNull(inventory, "Inventory should not be null");
    }

    @Test
    public void testPomodoroTimerInstance() {
        // Assuming PomodoroTimer implements Singleton properly
        PomodoroTimer timer = player.getTimer();
        assertNotNull(timer, "PomodoroTimer should not be null");
    }

    @Test
    public void testSetAndGetBalance() {
        // Test setting and getting balance for Player
        player.setBalance(100);
        assertEquals(100, player.getBalance(), "Player's balance should be updated to 100");
    }


    @Test
    public void testResetInstance() {
        // Test resetting the singleton instance
        Player.resetInstance();
        Player newPlayer = Player.getInstance();
        assertNotSame(player, newPlayer, "After reset, the Player instance should be different");
    }
}