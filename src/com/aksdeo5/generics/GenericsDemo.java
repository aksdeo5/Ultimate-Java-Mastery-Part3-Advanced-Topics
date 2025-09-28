package com.aksdeo5.generics;

public class GenericsDemo {
  public static void launch() {
    var user = new User(5);
    var instructor = new Instructor(7);
    Utils.printUser(user);
    Utils.printUser(instructor);

    var users = new GenericList<User>();
    var instructors = new GenericList<Instructor>();
    @SuppressWarnings("unused")
    var courses = new GenericList<Course>();
    Utils.printUsers(users);
    Utils.printUsers(instructors);
    // Utils.printUsers(courses);
  }
}
