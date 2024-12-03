package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PomodoroTimerTest {

    private PomodoroTimer pomodoroTimer;

    @BeforeEach
    public void setUp() {
        // Reset the PomodoroTimer singleton instance before each test to ensure clean state
        PomodoroTimer.getInstance(0, false); // Or any default values that should reset the instance
        pomodoroTimer = PomodoroTimer.getInstance();
    }

    @Test
    public void testPomodoroTimerSingleton() {
        // Test Singleton property of PomodoroTimer
        PomodoroTimer anotherPomodoroTimer = PomodoroTimer.getInstance();
        assertSame(pomodoroTimer, anotherPomodoroTimer, "PomodoroTimer instances should be the same");
    }

    @Test
    public void testGetTime() {
        // Test getting the current time value
        pomodoroTimer.setTime(1500); // 25 minutes in seconds
        assertEquals(1500, pomodoroTimer.getTime(), "Timer should return the correct time value");
    }

    @Test
    public void testSetTime() {
        // Test setting the time value
        pomodoroTimer.setTime(900); // 15 minutes in seconds
        assertEquals(900, pomodoroTimer.getTime(), "Timer should update the time value correctly");
    }

    @Test
    public void testIsBreaking() {
        // Test the initial break status
        assertFalse(pomodoroTimer.isBreaking(), "Initially, the timer should not be in a break state");

        // Set the timer to break state and check again
        pomodoroTimer.setBreaking(true);
        assertTrue(pomodoroTimer.isBreaking(), "Timer should be in a break state after setting it to true");
    }

    @Test
    public void testSetBreaking() {
        // Test setting the break status
        pomodoroTimer.setBreaking(true);
        assertTrue(pomodoroTimer.isBreaking(), "Break status should be set to true");

        pomodoroTimer.setBreaking(false);
        assertFalse(pomodoroTimer.isBreaking(), "Break status should be set to false");
    }

    @Test
    public void testCooldownFunctions() {
        // Test setting and getting cooldowns
        pomodoroTimer.setPlayCooldown(30);
        assertEquals(30, pomodoroTimer.getPlayCooldown(), "Play cooldown should be correctly set and retrieved");

        pomodoroTimer.setVetCooldown(60);
        assertEquals(60, pomodoroTimer.getVetCooldown(), "Vet cooldown should be correctly set and retrieved");

        pomodoroTimer.setExerciseCooldown(120);
        assertEquals(120, pomodoroTimer.getExerciseCooldown(), "Exercise cooldown should be correctly set and retrieved");
    }

    @Test
    public void testToString() {
        // Test the toString method
        pomodoroTimer.setTime(1500); // Set timer to 25 minutes
        String expectedString = "Timer{\n" +
                "time=1500,\n" +
                "}\n";
        assertEquals(expectedString, pomodoroTimer.toString(), "toString should return the correct string representation");
    }
}