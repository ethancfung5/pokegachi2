package com.example;

public class Timer {
  private int time;
  private static Timer instance;

  // Constructor
  public Timer(int time) {
    this.time = time;
  }
  public Timer() {
    this.time = 0;
  }

  // Static method to get the single instance
  public static Timer getInstance() {
    if (instance == null) {
      instance = new Timer();
    }
    return instance;
  }
  public static Timer getInstance(int time) {
    if (instance == null) {
      instance = new Timer(time);
    }
    return instance;
  }

  // Getter
  public int getTime() {
    return time;
  }

  // Setter
  public void setTime(int time) {
    this.time = time;
  }

  // toString Method
  @Override
  public String toString() {
    return "Timer{\n" +
        "time=" + time + ",\n" +
        "}\n";
  }
}
