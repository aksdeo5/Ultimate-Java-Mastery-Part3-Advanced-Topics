package com.aksdeo5.concurrency;

public class DownloadStatus {
  private int totalBytes;

  public void incrementTotalBytes() {
    totalBytes++;
  }

  public int getTotalBytes() {
    return totalBytes;
  }
}
