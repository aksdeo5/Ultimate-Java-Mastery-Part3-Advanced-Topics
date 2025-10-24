package com.aksdeo5.executors;

import java.util.concurrent.CompletableFuture;

public class ExecutorsDemo {

  private static int toFahrenheit(int celcius) {
    return (int) (celcius * 1.8 + 32);
  }

  public static void launch() {
    CompletableFuture.supplyAsync(() -> 20)
        .thenApply(ExecutorsDemo::toFahrenheit)
        .thenAccept(System.out::println);
  }
}
