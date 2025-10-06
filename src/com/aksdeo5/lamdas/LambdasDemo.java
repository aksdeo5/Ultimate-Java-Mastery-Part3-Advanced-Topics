package com.aksdeo5.lamdas;

import java.util.function.UnaryOperator;

public class LambdasDemo {

  public static void launch() {
    UnaryOperator<Integer> square = n -> n * n;
    UnaryOperator<Integer> increment = n -> n + 1;

    var result = increment.andThen(square).apply(1);
    System.out.println(result);
  }

}
