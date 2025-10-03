package com.aksdeo5.lamdas;

public class LambdasDemo {
  private static String prefixStatic = "-";
  private String prefixInstance = "-";

  public void run() {
    greet(message -> System.out.println(prefixInstance + message));
    greet(message -> System.out.println(this.prefixInstance + message));
  }

  public static void launch() {
    String prefixLocal = "-";
    greet(message -> System.out.println(prefixLocal + message));
    greet(message -> System.out.println(prefixStatic + message));
  }

  public static void greet(Printer printer) {
    printer.print("Hello, world!");
  }

}
