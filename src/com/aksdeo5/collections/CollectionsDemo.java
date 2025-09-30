package com.aksdeo5.collections;

import com.aksdeo5.generics.GenericList;

public class CollectionsDemo {

  public static void launch() {
    var list = new GenericList<String>();

    // The following for-each statement yields compiler error.
    // for (String element : list) {
    // }
  }

}
