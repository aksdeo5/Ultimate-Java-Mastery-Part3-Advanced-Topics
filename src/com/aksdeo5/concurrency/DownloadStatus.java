package com.aksdeo5.concurrency;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DownloadStatus {
  private int totalBytes;
  private Lock lock = new ReentrantLock();

  public void incrementTotalBytes() {
    lock.lock();
    totalBytes++;
    lock.unlock();
  }

  public int getTotalBytes() {
    return totalBytes;
  }
}
