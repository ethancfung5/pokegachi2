package com.example;

/**
 * Represents a Pomodoro Timer, managing the timer state, break status, and cooldowns for various actions.
 * <p>
 * This class follows the Singleton design pattern to ensure that only one instance of the PomodoroTimer exists
 * at any time. It provides methods to get and set the timer, break status, and action cooldowns.
 * 
 * @author Group 9
 * @version 1.0
 */
public class PomodoroTimer {
  private int time;
  private boolean breaking;
  private static PomodoroTimer instance;
  private int playCooldown;
  private int vetCooldown;
  private int exerciseCooldown;

  /**
  * Constructs a PomodoroTimer with specified initial time and break status.
  * 
  * @param time The initial time for the timer (in seconds).
  * @param breaking The initial break status.
  */
  public PomodoroTimer(int time, boolean breaking) {
    this.time = time;
    this.breaking = breaking;
    this.playCooldown = 0;
    this.vetCooldown = 0;
    this.exerciseCooldown = 0;
  }

  /**
  * Constructs a PomodoroTimer with default initial values.
  */
  public PomodoroTimer() {
    this.time = 0;
    this.breaking = false;
    this.playCooldown = 0;
    this.vetCooldown = 0;
    this.exerciseCooldown = 0;
  }

  /**
  * Retrieves the single instance of the PomodoroTimer, creating it if it does not exist.
  * 
  * @return The singleton instance of the PomodoroTimer.
  */
  public static PomodoroTimer getInstance() {
    if (instance == null) {
      instance = new PomodoroTimer();
    }
    return instance;
  }
  /**
  * Retrieves the single instance of the PomodoroTimer with specified initial values, creating it if it does not exist.
  * 
  * @param time     The initial time for the timer (in seconds).
  * @param breaking The initial break status.
  * @return The singleton instance of the PomodoroTimer.
  */
  public static PomodoroTimer getInstance(int time, boolean breaking) {
    if (instance == null) {
      instance = new PomodoroTimer(time, breaking);
    }
    return instance;
  }

  /**
  * Gets the current timer value.
  * 
  * @return The current timer value (in seconds).
  */
  public int getTime() {
    return time;
  }

  /**
  * Checks if the timer is currently in a break state.
  * 
  * @return True if the timer is in a break state, false otherwise.
  */
  public boolean isBreaking() {
    return breaking;
  }

  /**
  * Sets the timer value.
  * 
  * @param time The new timer value (in seconds).
  */
  public void setTime(int time) {
    this.time = time;
  }

  /**
  * Sets the break status of the timer.
  * 
  * @param breaking True to set the timer to break mode, false otherwise.
  */
  public void setBreaking(boolean breaking) {
    this.breaking = breaking;
  }

  /**
   * Sets the cooldown for the play action.
   * 
   * @param newPlayCooldown The new cooldown value (in seconds).
   */
  public void setPlayCooldown(int newPlayCooldown) {
      this.playCooldown = newPlayCooldown;
  }

  /**
   * Gets the cooldown for the play action.
   * 
   * @return The play cooldown value (in seconds).
   */
  public int getPlayCooldown() {
      return this.playCooldown;
  }

  /**
   * Sets the cooldown for the vet action.
   * 
   * @param newVetCooldown The new cooldown value (in seconds).
   */
  public void setVetCooldown(int newVetCooldown) {
      this.vetCooldown = newVetCooldown;
  }

  /**
   * Gets the cooldown for the vet action.
   * 
   * @return The vet cooldown value (in seconds).
   */
  public int getVetCooldown() {
      return this.vetCooldown;
  }

  /**
   * Sets the cooldown for the exercise action.
   * 
   * @param newExerciseCooldown The new cooldown value (in seconds).
   */
  public void setExerciseCooldown(int newExerciseCooldown) {
      this.exerciseCooldown = newExerciseCooldown;
  }

  /**
   * Gets the cooldown for the exercise action.
   * 
   * @return The exercise cooldown value (in seconds).
   */
  public int getExerciseCooldown() {
      return this.exerciseCooldown;
  }

  /**
   * Returns a string representation of the PomodoroTimer, including the current time.
   * 
   * @return A string describing the current state of the PomodoroTimer.
   */
  @Override
  public String toString() {
      return "Timer{\n" +
              "time=" + time + ",\n" +
              "}\n";
  }
}