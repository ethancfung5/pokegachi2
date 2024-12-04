package com.example.Integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.Player;
import com.example.PomodoroTimer;

public class PlayerPomodoroTimerIntegrationTest {
    
    @Test
    public void testPomodoroTimerAndPlayerIntegration() {
        Player player = Player.getInstance();
        PomodoroTimer timer = player.getTimer();
        
        assertEquals(timer, PomodoroTimer.getInstance(), "Player's Pomodoro Timer should be same as the static instance.");

        timer.setTime(1500); // 25 minutes in seconds
        assertEquals(1500, timer.getTime(), "PomodoroTimer should have the correct time.");
    }
}
