package com.aksdeo5.concurrency;

public class ConcurrencyDemo {

  public static void launch() {
    System.out.println(Thread.currentThread().getName());

    for (int i = 0; i < 10; i++)
      new Thread(new DownloadFileTask()).start();
  }

}
