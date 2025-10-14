package com.aksdeo5.streams;

import java.util.List;

public class StreamsDemo {

  public static void launch() {
    var movies = List.of(
        new Movie("a", 10),
        new Movie("b", 20),
        new Movie("c", 30));

    // Slicing streams

    // Pagination
    final int pageSize = 10;
    final int pageNo = 3;
    movies.stream()
        .skip((pageNo - 1) * pageSize)
        .limit(pageSize)
        .forEach(movie -> System.out.println(movie.getTitle()));

    movies.stream()
        .takeWhile(movie -> movie.getLikes() < 30)
        .forEach(movie -> System.out.println(movie.getTitle()));

    movies.stream()
        .dropWhile(movie -> movie.getLikes() < 30)
        .forEach(movie -> System.out.println(movie.getTitle()));
  }

}
