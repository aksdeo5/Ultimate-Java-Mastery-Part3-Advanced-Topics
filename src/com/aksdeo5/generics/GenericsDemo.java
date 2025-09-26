package com.aksdeo5.generics;

public class GenericsDemo {
  public static void launch() {
    var user1 = new User(5);
    var user2 = new User(7);

    if (user1.compareTo(user2) < 0)
      System.out.println("user1 < user2");
    else if (user1.compareTo(user2) == 0)
      System.out.println("user1 = user2");
    else
      System.out.println("user1 > user2");
  }
}
