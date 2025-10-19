package com.aksdeo5.concurrency;

import java.util.ArrayList;
import java.util.List;

public class ConcurrencyDemo {

  public static void launch() {
    var status = new DownloadStatus();

    List<Thread> threads = new ArrayList<>();
    for (int i = 0; i < 10; i++)
      threads.add(new Thread(new DownloadFileTask(status)));

    for (var thread : threads)
      thread.start();

    for (var thread : threads)
      try {
        thread.join();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }

    System.out.println(status.getTotalBytes());
  }

}
