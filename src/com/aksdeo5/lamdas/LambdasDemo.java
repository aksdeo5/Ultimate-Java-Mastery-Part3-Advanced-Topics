package com.aksdeo5.lamdas;

import java.util.function.BinaryOperator;
import java.util.function.Function;

public class LambdasDemo {

  public static void launch() {
    BinaryOperator<Integer> add = (a, b) -> a + b;
    Function<Integer, Integer> square = n -> n * n;

    var result = add.andThen(square).apply(1, 2);
    System.out.println(result);
  }

}
