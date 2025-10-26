package com.aksdeo5.executors;

import java.util.concurrent.CompletableFuture;

public class ExecutorsDemo {

  public static void launch() {
    var first = CompletableFuture.supplyAsync(() -> "20USD")
        .thenApply(str -> Integer.parseInt(str.replace("USD", "")));
    var second = CompletableFuture.supplyAsync(() -> 0.9);

    first.thenCombine(second, (price, rate) -> price * rate)
        .thenAccept(System.out::println);
  }

}
