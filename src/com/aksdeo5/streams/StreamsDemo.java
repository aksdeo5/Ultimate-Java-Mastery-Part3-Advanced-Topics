package com.aksdeo5.streams;

import java.util.List;
import java.util.function.Predicate;

public class StreamsDemo {

  public static void launch() {
    var movies = List.of(
        new Movie("a", 10),
        new Movie("b", 20),
        new Movie("c", 30));

    Predicate<Movie> isPopular = movie -> movie.getLikes() > 10;
    movies.stream()
        .filter(isPopular)
        .forEach(movie -> System.out.println(movie.getTitle()));
  }

}
