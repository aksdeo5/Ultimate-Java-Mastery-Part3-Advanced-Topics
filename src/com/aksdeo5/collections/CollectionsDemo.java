package com.aksdeo5.collections;

import java.util.Iterator;

import com.aksdeo5.generics.GenericList;

public class CollectionsDemo {

  public static void launch() {
    var list = new GenericList<String>();

    list.add("a");
    list.add("b");

    // Iterating using iterator explicitly.
    Iterator<String> iterator = list.iterator();
    while (iterator.hasNext())
      System.out.println(iterator.next());

    // Iterating using for-each statement: Syntactical sugar over iterable.
    for (String element : list)
      System.out.println(element);
  }

}
