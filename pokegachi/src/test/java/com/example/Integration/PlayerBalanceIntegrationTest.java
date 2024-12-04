package com.example.Integration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.example.Player;

public class PlayerBalanceIntegrationTest {
    
    @Test
    public void testPlayerBalanceInteraction() {
        Player player = Player.getInstance();
        // Set the initial balance
        player.setBalance(500);
        
        // Get the singleton balance instance from Player
        Player.Balance balance = Player.Balance.getInstance();
        
        // Assert the balance is correct in both places (directly from Player and from Balance singleton)
        assertEquals(500, player.getBalance(), "Balance should be correctly set in Player");
        assertEquals(500, balance.getBalance(), "Balance singleton should reflect the same value as Player");
    }
}

