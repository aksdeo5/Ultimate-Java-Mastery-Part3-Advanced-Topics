package com.aksdeo5.concurrency;

import java.util.ArrayList;
import java.util.List;

public class ConcurrencyDemo {

  public static void launch() {
    List<DownloadFileTask> tasks = new ArrayList<>();
    List<Thread> threads = new ArrayList<>();
    for (int i = 0; i < 10; i++) {
      var task = new DownloadFileTask();
      tasks.add(task);
      threads.add(new Thread(task));
    }

    for (var thread : threads)
      thread.start();

    for (var thread : threads)
      try {
        thread.join();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }

    var totalBytesDownloaded = tasks.stream()
        .map(t -> t.getStatus().getTotalBytes())
        .reduce(0, Integer::sum);

    System.out.println(totalBytesDownloaded);
  }

}
