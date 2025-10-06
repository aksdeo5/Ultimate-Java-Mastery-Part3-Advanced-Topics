package com.aksdeo5.lamdas;

import java.util.function.Function;

public class LambdasDemo {

  public static void launch() {
    Function<String, Integer> map = str -> str.length();

    var result = map.apply("Sky");
    System.out.println(result);
  }

}
