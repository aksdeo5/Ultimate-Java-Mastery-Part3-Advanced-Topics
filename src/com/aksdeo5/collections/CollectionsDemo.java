package com.aksdeo5.collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CollectionsDemo {

  public static void launch() {
    // Set<String> set = new HashSet<>();
    // set.add("sky");
    // set.add("is");
    // set.add("blue");
    // set.add("blue");

    // Collection<String> collection = new ArrayList<>();
    // Collections.addAll(collection, "a", "b", "c", "a");
    // Set<String> set = new HashSet<>(collection);

    Set<String> set = new HashSet<>(Arrays.asList("a", "b", "c", "d"));
    Set<String> other = new HashSet<>(Arrays.asList("c", "d", "e", "f"));

    // // Union
    // set.addAll(other);

    // // Intersection
    // set.retainAll(other);

    // Differecne
    set.removeAll(other);

    System.out.println(set);
  }

}
