package com.aksdeo5.lamdas;

import java.util.List;
import java.util.function.Consumer;

public class LambdasDemo {

  public static void launch() {
    List<String> list = List.of("a", "b", "c");
    Consumer<String> print = str -> System.out.println(str);
    Consumer<String> printUpperCase = str -> System.out.println(str.toUpperCase());

    list.forEach(print.andThen(printUpperCase));
  }

}
