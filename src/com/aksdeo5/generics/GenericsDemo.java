package com.aksdeo5.generics;

public class GenericsDemo {
  public static void launch() {
    var list = new GenericList<Integer>();
    // add(E e) method now explicitly accepts only Integers
    list.add(1);

    // Following lines yield complier error
    // list.add("1");
    // list.add(new User());

    // get(int index) method now explicitly returns Integer reference
    int number = list.get(0);

    System.out.println(number);
  }
}
