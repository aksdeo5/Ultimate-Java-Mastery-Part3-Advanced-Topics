package com.aksdeo5.collections;

import java.util.HashMap;
import java.util.Map;

public class CollectionsDemo {

  public static void launch() {
    var c1 = new Customer("a", "e1");
    var c2 = new Customer("b", "e2");

    Map<String, Customer> map = new HashMap<>();
    map.put(c1.getEmail(), c1);
    map.put(c2.getEmail(), c2);

    // // O(0)
    // var customer = map.get("e1");
    // var customer = map.get("e10");

    // var unknown = new Customer("Unknown", "");
    // var customer = map.getOrDefault("e10", unknown);

    // System.out.println(customer);

    // var exists = map.containsKey("e10");
    // System.out.println(exists);

    // map.replace("e1", new Customer("a++", "e1"));
    // System.out.println(map);

    // // Following for-each statement yields compiler error.
    // for (var element : map) {
    // }

    // for (var key : map.keySet())
    // System.out.println(key);

    // for (var entry : map.entrySet())
    // System.out.println(String.format("%s | %s | %s", entry, entry.getKey(),
    // entry.getValue()));

    for (var customer : map.values())
      System.out.println(customer);
  }

}
