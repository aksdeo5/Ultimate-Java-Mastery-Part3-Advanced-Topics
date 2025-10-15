package com.aksdeo5.streams;

import java.util.Comparator;
import java.util.List;

public class StreamsDemo {

    public static void launch() {
        var movies = List.of(
                new Movie("a", 10),
                new Movie("c", 30),
                new Movie("b", 20));

        movies.stream()
                .sorted(Comparator.comparing(Movie::getTitle).reversed())
                .forEach(m -> System.out.println(m.getTitle()));
    }

}
