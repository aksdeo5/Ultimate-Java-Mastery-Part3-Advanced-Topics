package com.aksdeo5.concurrency;

public class ConcurrencyDemo {

  public static void launch() {
    System.out.println(Thread.currentThread().getName());

    Thread thread = new Thread(new DownloadFileTask());
    thread.start();

    try {
      Thread.sleep(1000);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }

    thread.interrupt();
  }

}
