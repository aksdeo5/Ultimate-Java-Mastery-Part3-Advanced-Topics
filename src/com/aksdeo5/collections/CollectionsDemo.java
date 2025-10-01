package com.aksdeo5.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsDemo {

  public static void launch() {
    List<String> list = new ArrayList<>();
    // collection.add("a");
    // collection.add("b");
    // collection.add("c");

    Collections.addAll(list, "a", "b", "c", "a");

    // list.add(0, "!");
    // System.out.println(list.get(0));
    // list.set(0, "a+");
    // String removed = list.remove(0);
    // System.out.println(list.indexOf("a"));
    // System.out.println(list.lastIndexOf("a"));
    // System.out.println(list.indexOf("+a"));
    // System.out.println(list.subList(0, 3));

    System.out.println(list);
  }

}
