package com.aksdeo5.projects;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;

import com.aksdeo5.executors.LongTask;

public class FlightService {
  public List<CompletableFuture<Quote>> getQuotesAsync() {
    var sites = List.of("site1", "site2", "site3");
    return sites.stream()
        .map(this::getQuoteAsync)
        .toList();
  }

  public CompletableFuture<Quote> getQuoteAsync(String site) {
    return CompletableFuture.supplyAsync(() -> {
      System.out.println("Getting quote from " + site);
      LongTask.simulate(1_000 + new Random().nextInt(2_000));
      var price = 100 + new Random().nextInt(10);
      return new Quote(site, price);
    });
  }
}
