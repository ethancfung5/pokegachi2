package com.example.Integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.Player;
import com.example.Pet;

public class PlayerPetIntegrationTest {
    
    @Test
    public void testPlayerAndPetIntegration() {
        Player player = Player.getInstance();
        
        Pet pet = Pet.getInstance("Bubbles", "Squirt", 1, false, 100, 100, 100, 100, false);
        player.setPet(pet);
        
        assertNotNull(player.getPet(), "Player should have a pet after assignment.");
        assertEquals("Bubbles", player.getPet().getName(), "Pet name should match the assigned name.");
    }

    @Test
    public void testPlayerAndPetAfterReset() {
        // create player and pet instances
        Player player = Player.getInstance();
        Pet pet = Pet.getInstance("Bubbles", "Squirt", 1, false, 100, 100, 100, 100, false);
        player.setPet(pet);
        
        // Reset the Player and pet instances
        Player.resetInstance();
        player = Player.getInstance();

        // Ensure the player doesn't have a pet after reset
        assertEquals(Pet.getInstance(), player.getPet(), "Player pet should be same as static pet instance.");
    }

}
