package com.aksdeo5.concurrency;

import java.util.concurrent.atomic.AtomicInteger;

public class DownloadStatus {
  private AtomicInteger totalBytes = new AtomicInteger();

  public void incrementTotalBytes() {
    totalBytes.incrementAndGet();
  }

  public int getTotalBytes() {
    return totalBytes.get();
  }
}
