package com.aksdeo5.generics;

public class GenericsDemo {
  public static void launch() {
    var list = new List();
    list.add(1);

    var userList = new UserList();
    userList.add(new User());
  }
}
