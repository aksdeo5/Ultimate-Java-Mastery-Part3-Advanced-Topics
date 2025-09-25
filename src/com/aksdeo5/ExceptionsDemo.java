package com.aksdeo5;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExceptionsDemo {

  public static void launch() {
    try {
      FileReader reader = new FileReader("file.txt");
    } catch (FileNotFoundException e) {
      System.out.println(e.getMessage());
    }
  }

  @SuppressWarnings("unused")
  private static void sayHello(String name) {
    System.out.println("Hello " + name.toUpperCase());
  }

}
