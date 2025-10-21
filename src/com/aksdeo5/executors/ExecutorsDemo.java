package com.aksdeo5.executors;

public class ExecutorsDemo {

  public static void launch() {
    var service = new MailService();
    service.sendAsync();
    System.out.println("Hello, world!");

    try {
      Thread.sleep(5000);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }
}
