package com.aksdeo5.exceptions;

public class ExceptionsDemo {

  public static void launch() throws Exception {
    var account = new Account();
    try {
      account.withdraw(100);
    } catch (Exception e) {
      System.out.println(e.getCause().getMessage());
    }
  }

  @SuppressWarnings("unused")
  private static void sayHello(String name) {
    System.out.println("Hello " + name.toUpperCase());
  }

}
