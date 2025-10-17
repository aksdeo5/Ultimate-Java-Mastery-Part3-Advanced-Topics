package com.aksdeo5.concurrency;

public class ConcurrencyDemo {

  public static void launch() {
    System.out.println(Thread.activeCount());
    System.out.println(Runtime.getRuntime().availableProcessors());
  }

}
