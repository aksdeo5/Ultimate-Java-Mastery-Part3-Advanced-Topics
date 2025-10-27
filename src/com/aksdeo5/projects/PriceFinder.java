package com.aksdeo5.projects;

public class PriceFinder {

  public static void launch() {
    var service = new FlightService();
    service.getQuotesAsync()
        .forEach(future -> future.thenAccept(System.out::println));

    try {
      Thread.sleep(10_000);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }

}
