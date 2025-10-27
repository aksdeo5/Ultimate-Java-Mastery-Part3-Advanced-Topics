package com.aksdeo5.projects;

import java.time.Duration;
import java.time.LocalTime;
import java.util.concurrent.CompletableFuture;

public class PriceFinder {

  public static void launch() {
    var service = new FlightService();
    var start = LocalTime.now();
    var futures = service.getQuotesAsync();
    futures
        .forEach(future -> future.thenAccept(System.out::println));

    CompletableFuture
        .allOf(futures.toArray(new CompletableFuture[0]))
        .thenRunAsync(() -> {
          var delay = Duration.between(start, LocalTime.now()).toMillis();
          System.out.println(String.format("Retrieved all qutoes in %s msec.", delay));
        });

    try {
      Thread.sleep(10_000);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }

}
