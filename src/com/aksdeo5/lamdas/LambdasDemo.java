package com.aksdeo5.lamdas;

public class LambdasDemo {

  public LambdasDemo() {
  }

  public LambdasDemo(String message) {
    System.out.println(message);
  }

  public static void launch() {
    greet(LambdasDemo::printStatic);
    greet(LambdasDemo::new);
  }

  public static void greet(Printer printer) {
    printer.print("Hello, world!");
  }

  public static void printStatic(String message) {
    System.out.println(message);
  }

  public void run() {
    greetInstance(this::printInstance);
    greetInstance(LambdasDemo::new);
  }

  public void greetInstance(Printer printer) {
    printer.print("Hello, world!");
  }

  public void printInstance(String message) {
    System.out.println(message);
  }

}
