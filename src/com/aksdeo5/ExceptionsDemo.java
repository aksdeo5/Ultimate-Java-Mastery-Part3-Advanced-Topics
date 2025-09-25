package com.aksdeo5;

public class ExceptionsDemo {

  public static void launch() {
    var account = new Account();
    try {
      account.deposit(-1);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @SuppressWarnings("unused")
  private static void sayHello(String name) {
    System.out.println("Hello " + name.toUpperCase());
  }

}
