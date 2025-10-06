package com.aksdeo5.lamdas;

import java.util.function.Supplier;

public class LambdasDemo {

  public static void launch() {
    Supplier<Double> random = () -> Math.random();

    var value = random.get();
    System.out.println(value);
  }

}
