package com.aksdeo5.generics;

public class GenericsDemo {
  public static void launch() {
    var max = Utils.max(new User(5), new User(7));

    System.out.println(max);
  }
}
