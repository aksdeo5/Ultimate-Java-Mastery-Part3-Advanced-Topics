package com.aksdeo5.executors;

public class LongTask {

  public static void simulate(int delay) {
    try {
      Thread.sleep(delay);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }

}
