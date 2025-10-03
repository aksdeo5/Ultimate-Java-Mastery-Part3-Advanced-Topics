package com.aksdeo5.lamdas;

public class LambdasDemo {

  public static void launch() {
    greet(new ConsolePrinter());
  }

  public static void greet(Printer printer) {
    printer.print("Hello, world!");
  }

}
