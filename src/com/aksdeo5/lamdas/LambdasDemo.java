package com.aksdeo5.lamdas;

import java.util.function.Predicate;

public class LambdasDemo {

  public static void launch() {
    Predicate<String> isLongerThan5 = str -> str.length() > 5;

    var result = isLongerThan5.test("sky");
    System.out.println(result);
  }

}
