package com.aksdeo5.collections;

import com.aksdeo5.generics.GenericList;

public class CollectionsDemo {

  @SuppressWarnings("unused")
  public static void launch() {
    var list = new GenericList<String>();

    // Now the for-each statement no more yields compiler error.
    for (String element : list) {
    }
  }

}
