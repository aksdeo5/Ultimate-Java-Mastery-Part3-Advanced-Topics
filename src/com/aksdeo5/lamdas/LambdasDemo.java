package com.aksdeo5.lamdas;

import java.util.function.Predicate;

public class LambdasDemo {

  public static void launch() {
    Predicate<String> hasLeftBrace = str -> str.startsWith("{");
    Predicate<String> hasRightBrace = str -> str.endsWith("}");

    var result = hasLeftBrace.and(hasRightBrace).test("{key=value}");
    System.out.println(result);
  }

}
