package com.aksdeo5.generics;

public class User implements Comparable<User>, Cloneable {
  private int points;

  public User(int points) {
    this.points = points;
  }

  @Override
  public String toString() {
    return "User [points=" + points + "]";
  }

  @Override
  public int compareTo(User other) {
    return points - other.points;
  }
}
