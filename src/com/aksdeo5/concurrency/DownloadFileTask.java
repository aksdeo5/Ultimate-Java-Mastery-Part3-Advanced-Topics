package com.aksdeo5.concurrency;

public class DownloadFileTask implements Runnable {

  private DownloadStatus status;

  public DownloadFileTask(DownloadStatus status) {
    this.status = status;
  }

  @Override
  public void run() {
    System.out.println("Downloading a file: " + Thread.currentThread().getName());

    for (int i = 1; i <= 1000_000; i++)
      status.incrementTotalBytes();

    status.done();
    synchronized (status) {
      status.notifyAll();
    }

    System.out.println("Download complete: " + Thread.currentThread().getName());
  }

}
