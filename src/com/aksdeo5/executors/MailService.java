package com.aksdeo5.executors;

import java.util.concurrent.CompletableFuture;

public class MailService {
  public void send() {
    LongTask.simulate(3_000);
    System.out.println("Email sent.");
  }

  public CompletableFuture<Void> sendAsync() {
    return CompletableFuture.runAsync(() -> send());
  }
}
