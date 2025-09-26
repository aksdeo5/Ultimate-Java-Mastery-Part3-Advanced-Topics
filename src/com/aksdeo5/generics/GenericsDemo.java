package com.aksdeo5.generics;

public class GenericsDemo {
  public static void launch() {
    // Following line yields compiler error.
    // Type paramater E in GenericList<E> is bounded to accept only type arguments
    // which are comparable and clonable, but Integer is not clonable.
    // var numbers = new GenericList<Integer>();

    // The type arugument User is both comparable and clonable.
    @SuppressWarnings("unused")
    var users = new GenericList<User>();
  }
}
