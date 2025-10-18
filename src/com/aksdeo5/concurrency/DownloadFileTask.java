package com.aksdeo5.concurrency;

public class DownloadFileTask implements Runnable {

  @Override
  public void run() {
    System.out.println("Downloading a file: " + Thread.currentThread().getName());

    for (int i = 1; i <= Integer.MAX_VALUE; i++) {
      if (Thread.currentThread().isInterrupted())
        return;
      System.out.println("Downloading a byte " + i);
    }

    System.out.println("Download complete: " + Thread.currentThread().getName());
  }

}
