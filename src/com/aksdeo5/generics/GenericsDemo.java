package com.aksdeo5.generics;

public class GenericsDemo {
  public static void launch() {
    Utils.print("year", 1993);

    System.out.println(new KeyValuePair<String, Integer>("year", 1993));
  }
}
