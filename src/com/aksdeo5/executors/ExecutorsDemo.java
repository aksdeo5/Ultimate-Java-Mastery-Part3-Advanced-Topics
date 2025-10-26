package com.aksdeo5.executors;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class ExecutorsDemo {

  public static void launch() {
    var first = CompletableFuture.supplyAsync(() -> 1);
    var second = CompletableFuture.supplyAsync(() -> 2);
    var third = CompletableFuture.supplyAsync(() -> 3);

    CompletableFuture.allOf(first, second, third)
        .thenRun(() -> {
          try {
            var results = List.of(first.get(), second.get(), third.get());
            System.out.println(results);
          } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
          }
        });

  }

}
