package com.aksdeo5.executors;

import java.util.concurrent.CompletableFuture;

public class ExecutorsDemo {

  public static void launch() {
    var future = CompletableFuture.supplyAsync(() -> 1);

    future.thenAcceptAsync((result) -> {
      System.out.println(Thread.currentThread().getName());
      System.out.println(result);
    });

    try {
      Thread.sleep(2000);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }
}
