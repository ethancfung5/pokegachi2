package com.example;

public class PomodoroTimer {
  private int time;
  private boolean breaking;
  private static PomodoroTimer instance;
  private int playCooldown;
  private int vetCooldown;
  private int exerciseCooldown;

  // Constructor
  public PomodoroTimer(int time, boolean breaking) {
    this.time = time;
    this.breaking = breaking;
    this.playCooldown = 0;
    this.vetCooldown = 0;
    this.exerciseCooldown = 0;
  }

  public PomodoroTimer() {
    this.time = 0;
    this.breaking = false;
    this.playCooldown = 0;
    this.vetCooldown = 0;
    this.exerciseCooldown = 0;
  }

  
  /** 
   * @return PomodoroTimer
   */
  // Static method to get the single instance
  public static PomodoroTimer getInstance() {
    if (instance == null) {
      instance = new PomodoroTimer();
    }
    return instance;
  }

  public static PomodoroTimer getInstance(int time, boolean breaking) {
    if (instance == null) {
      instance = new PomodoroTimer(time, breaking);
    }
    return instance;
  }

  // Getter
  public int getTime() {
    return time;
  }

  public boolean isBreaking() {
    return breaking;
  }

  // Setter
  public void setTime(int time) {
    this.time = time;
  }

  public void setBreaking(boolean breaking) {
    this.breaking = breaking;
  }

  public void setPlayCooldown(int newPlayCooldown) {
    this.playCooldown = newPlayCooldown;
  }

  public int getPlayCooldown() {
    return this.playCooldown;
  }

  public void setVetCooldown(int newVetCooldown) {
    this.vetCooldown = newVetCooldown;
  }

  public int getVetCooldown() {
    return this.vetCooldown;
  }

  public void setExerciseCooldown(int newExerciseCooldown) {
    this.exerciseCooldown = newExerciseCooldown;
  }

  public int getExerciseCooldown() {
    return this.exerciseCooldown;
  }

  // toString Method
  @Override
  public String toString() {
    return "Timer{\n" +
        "time=" + time + ",\n" +
        "}\n";
  }
}
