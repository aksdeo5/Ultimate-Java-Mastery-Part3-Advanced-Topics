package com.aksdeo5.generics;

public class GenericsDemo {
  public static void launch() {
    var list = new List();
    list.add(1);
    list.add("1");
    list.add(new User());

    @SuppressWarnings("unused")
    int number;
    number = (int) list.get(0);

    // Following lin throws ClassCastException
    number = (int) list.get(1);
  }
}
