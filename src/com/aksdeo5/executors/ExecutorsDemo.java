package com.aksdeo5.executors;

import java.util.concurrent.Executors;

public class ExecutorsDemo {

  public static void launch() {
    var executor = Executors.newFixedThreadPool(2);

    try {
      for (var i = 0; i < 10; i++)
        executor.submit(() -> System.out.println(Thread.currentThread().getName()));
    } finally {
      executor.shutdown();
    }
  }

}
