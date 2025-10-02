package com.aksdeo5.collections;

import java.util.ArrayList;
import java.util.List;

public class CollectionsDemo {

  public static void launch() {
    List<Customer> customers = new ArrayList<>();
    // O(n)
    for (var customer : customers)
      if (customer.getEmail().equals("e1"))
        System.out.println("Found!");
  }

}
