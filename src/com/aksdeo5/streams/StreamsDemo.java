package com.aksdeo5.streams;

import java.util.List;

public class StreamsDemo {

    public static void launch() {
        var movies = List.of(
                new Movie("a", 10),
                new Movie("b", 20),
                new Movie("c", 30));

        movies.stream()
                .filter(m -> m.getLikes() > 10)
                .peek(m -> System.out.println("Filtered: " + m.getTitle()))
                .map(Movie::getTitle)
                .peek(t -> System.out.println("Mapped: " + t))
                .forEach(System.out::println);
    }

}
