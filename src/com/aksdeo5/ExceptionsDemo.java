package com.aksdeo5;

public class ExceptionsDemo {

  public static void launch() {
    sayHello(null);
  }

  private static void sayHello(String name) {
    System.out.println("Hello " + name.toUpperCase());
  }

}
