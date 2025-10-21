package com.aksdeo5.executors;

import java.util.concurrent.CompletableFuture;

public class MailService {
  public void send() {
    LongTask.simulate();
    System.out.println("Email sent.");
  }

  public CompletableFuture<Void> sendAsync() {
    return CompletableFuture.runAsync(() -> send());
  }
}
