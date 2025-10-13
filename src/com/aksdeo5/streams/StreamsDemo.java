package com.aksdeo5.streams;

import java.util.List;

public class StreamsDemo {

  public static void launch() {
    List<Movie> movies = List.of(
        new Movie("a", 10),
        new Movie("b", 15),
        new Movie("c", 20));

    var count = 0L;

    // // Imperative Programming
    // for (Movie movie : movies)
    // if (movie.getLikes() > 10)
    // count++;

    // Declrative Programming
    count = movies.stream()
        .filter(movie -> movie.getLikes() > 10)
        .count();

    System.out.println(count);
  }

}
