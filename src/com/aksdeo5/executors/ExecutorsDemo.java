package com.aksdeo5.executors;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;

public class ExecutorsDemo {

  public static void launch() {
    Supplier<Integer> task = () -> 1;
    var future = CompletableFuture.supplyAsync(task);

    try {
      var result = future.get();
      System.out.println(result);

    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
    }

  }

}
