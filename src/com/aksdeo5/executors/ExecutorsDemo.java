package com.aksdeo5.executors;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class ExecutorsDemo {

  public static void launch() {
    var future = CompletableFuture.supplyAsync(() -> {
      LongTask.simulate(3_000);
      return 1;
    });

    try {
      var result = future.completeOnTimeout(1, 1, TimeUnit.SECONDS)
          .get();
      System.out.println(result);
    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
    }
  }

}
