package com.aksdeo5.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class CollectionsDemo {

  public static void launch() {
    Collection<String> collection = new ArrayList<>();
    // collection.add("a");
    // collection.add("b");
    // collection.add("c");

    Collections.addAll(collection, "a", "b", "c");

    // for (var element : collection)
    // System.out.println(element);

    // System.out.println(collection.size());
    // collection.remove("a");
    // collection.clear();
    // System.out.println(collection.isEmpty());
    // System.out.println(collection.contains("a"));

    // var objects = collection.toArray();
    // System.out.println(Arrays.toString(objects));
    // var strings = collection.toArray(new String[0]);
    // System.out.println(Arrays.toString(strings));

    // Collection<String> other = new ArrayList<>();
    // other.addAll(collection);
    // System.out.println(collection == other);
    // System.out.println(collection.equals(other));

    System.out.println(collection);
  }

}
