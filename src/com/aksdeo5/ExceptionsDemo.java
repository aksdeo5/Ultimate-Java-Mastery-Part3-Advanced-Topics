package com.aksdeo5;

import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ExceptionsDemo {

  public static void launch() {
    FileReader reader = null;
    try {
      reader = new FileReader("file.txt");
      int value = reader.read();
      new SimpleDateFormat().parse("");
    } catch (IOException | ParseException e) {
      System.out.println(e.getMessage());
    } finally {
      try {
        reader.close();
      } catch (IOException e) {
        e.printStackTrace();
      }
    }
  }

  @SuppressWarnings("unused")
  private static void sayHello(String name) {
    System.out.println("Hello " + name.toUpperCase());
  }

}
