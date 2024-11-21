package com.example;

public class Timer {
  private int time;

  // Constructor
  public Timer(int time) {
    this.time = time;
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
    return "Timer{" +
        "time=" + time +
        '}';
  }
}
