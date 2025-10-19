package com.aksdeo5.concurrency;

public class DownloadFileTask implements Runnable {

  private DownloadStatus status;

  public DownloadFileTask() {
    this.status = new DownloadStatus();
  }

  public DownloadStatus getStatus() {
    return status;
  }

  @Override
  public void run() {
    System.out.println("Downloading a file: " + Thread.currentThread().getName());

    for (int i = 1; i <= 10_000; i++)
      status.incrementTotalBytes();

    System.out.println("Download complete: " + Thread.currentThread().getName());
  }

}
