package com.example;

public class PomodoroTimer {
  private int time;
  private boolean breaking;
  private static PomodoroTimer instance;

  // Constructor
  public PomodoroTimer(int time) {
    this.time = time;
    this.breaking = false;
  }
  public PomodoroTimer() {
    this.time = 0;
    this.breaking = false;
  }

  // Static method to get the single instance
  public static PomodoroTimer getInstance() {
    if (instance == null) {
      instance = new PomodoroTimer();
    }
    return instance;
  }
  public static PomodoroTimer getInstance(int time) {
    if (instance == null) {
      instance = new PomodoroTimer(time);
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

  // toString Method
  @Override
  public String toString() {
    return "Timer{\n" +
        "time=" + time + ",\n" +
        "}\n";
  }
}
