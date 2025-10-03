package com.aksdeo5.lamdas;

public class LambdasDemo {

  public static void launch() {
    greet(new Printer() {

      @Override
      public void print(String message) {
        System.out.println(message);
      }

    });
  }

  public static void greet(Printer printer) {
    printer.print("Hello, world!");
  }

}
