package com.aksdeo5.concurrency;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrencyDemo {

  public static void launch() {
    Map<Integer, String> map = new ConcurrentHashMap<>();

    map.put(1, "a");
    map.get(1);
    map.remove(1);
  }

}
