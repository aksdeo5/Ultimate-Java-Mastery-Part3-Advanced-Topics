package com.aksdeo5.concurrency;

import java.util.concurrent.atomic.LongAdder;

public class DownloadStatus {
  private LongAdder totalBytes = new LongAdder();

  public void incrementTotalBytes() {
    totalBytes.increment();
  }

  public int getTotalBytes() {
    return totalBytes.intValue();
  }
}
