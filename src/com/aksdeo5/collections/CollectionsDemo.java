package com.aksdeo5.collections;

import java.util.Iterator;

import com.aksdeo5.generics.GenericList;

public class CollectionsDemo {

  public static void launch() {
    var list = new GenericList<String>();

    Iterator<String> iterator = list.iterator();
    while (iterator.hasNext()) {
      var element = iterator.next();
      System.out.println(element);
    }
  }

}
