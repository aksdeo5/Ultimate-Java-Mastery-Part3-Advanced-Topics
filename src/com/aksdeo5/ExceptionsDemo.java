package com.aksdeo5;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ExceptionsDemo {

  public static void launch() {
    try (FileReader reader = new FileReader("file.txt");
        FileWriter writer = new FileWriter("file.txt");) {
      int value = reader.read();
      new SimpleDateFormat().parse("");
    } catch (IOException | ParseException e) {
      e.printStackTrace();
    }
  }

  @SuppressWarnings("unused")
  private static void sayHello(String name) {
    System.out.println("Hello " + name.toUpperCase());
  }

}
