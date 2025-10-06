package com.aksdeo5.lamdas;

import java.util.function.Function;

public class LambdasDemo {

  public static void launch() {
    // "key:value"
    // First: "key=value"
    // Second: "{key=value}"

    Function<String, String> replaceColon = (str) -> str.replace(":", "=");
    Function<String, String> addBraces = (str) -> String.format("%s%s%s", "{", str, "}");

    var result = replaceColon.andThen(addBraces).apply("key:value");
    System.out.println(result);
  }

}
