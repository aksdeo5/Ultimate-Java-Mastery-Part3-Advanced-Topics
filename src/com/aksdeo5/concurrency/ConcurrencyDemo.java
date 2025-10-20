package com.aksdeo5.concurrency;

public class ConcurrencyDemo {

  public static void launch() {
    var status = new DownloadStatus();

    var thread1 = new Thread(new DownloadFileTask(status));
    var thread2 = new Thread(() -> {
      while (!status.isDone()) {
        try {
          synchronized (status) {
            status.wait();
          }
        } catch (InterruptedException e) {
          e.printStackTrace();
        }
      }
      System.out.println(status.getTotalBytes());
    });

    thread1.start();
    thread2.start();
  }

}
