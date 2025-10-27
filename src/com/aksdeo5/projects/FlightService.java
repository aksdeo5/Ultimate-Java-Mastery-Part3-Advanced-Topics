package com.aksdeo5.projects;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

import com.aksdeo5.executors.LongTask;

public class FlightService {
  public CompletableFuture<Quote> getQuoteAsync(String site) {
    return CompletableFuture.supplyAsync(() -> {
      System.out.println("Getting quote from " + site);
      LongTask.simulate();
      var price = 100 + new Random().nextInt(10);
      return new Quote(site, price);
    });
  }
}
