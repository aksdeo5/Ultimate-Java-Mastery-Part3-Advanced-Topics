package com.aksdeo5.executors;

import java.util.concurrent.CompletableFuture;

public class ExecutorsDemo {

  public static void launch() {
    final String id = "id";
    getUserEmailAsync(id)
        .thenCompose(ExecutorsDemo::getUserPlaylistAsync)
        .thenAccept(System.out::println);
  }

  private static CompletableFuture<String> getUserPlaylistAsync(String email) {
    return CompletableFuture.supplyAsync(() -> "playlist");
  }

  private static CompletableFuture<String> getUserEmailAsync(String id) {
    return CompletableFuture.supplyAsync(() -> "email");
  }
}
