package com.aksdeo5.concurrency;

public class ConcurrencyDemo {

  public static void launch() {
    System.out.println(Thread.currentThread().getName());

    Thread thread = new Thread(new DownloadFileTask());
    thread.start();

    try {
      thread.join();
    } catch (InterruptedException e) {
      e.printStackTrace();
    }

    System.out.println("File is ready to be scanned.");
  }

}
