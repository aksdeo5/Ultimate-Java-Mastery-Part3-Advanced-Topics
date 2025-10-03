package com.aksdeo5.lamdas;

public class LambdasDemo {

  @SuppressWarnings("unused")
  public static void launch() {
    greet(message -> System.out.println(message));

    Printer printer = message -> System.out.println(message);
  }

  public static void greet(Printer printer) {
    printer.print("Hello, world!");
  }

}
