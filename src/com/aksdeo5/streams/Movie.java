package com.aksdeo5.streams;

@SuppressWarnings("unused")
public class Movie {
  private String title;
  private int likes;

  public Movie(String title, int likes) {
    this.title = title;
    this.likes = likes;
  }

  public int getLikes() {
    return likes;
  }
}
