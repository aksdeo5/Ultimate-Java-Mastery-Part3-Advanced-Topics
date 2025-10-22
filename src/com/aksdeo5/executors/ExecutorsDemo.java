package com.aksdeo5.executors;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class ExecutorsDemo {

  public static void launch() {
    var future = CompletableFuture.supplyAsync(() -> {
      System.out.println("Getting current weather...");
      throw new IllegalStateException();
    });

    try {
      var result = future.exceptionally(e -> 1).get();
      System.out.println(result);
    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
    }
  }
}
