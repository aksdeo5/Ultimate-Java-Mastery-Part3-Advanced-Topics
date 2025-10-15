package com.aksdeo5.streams;

import java.util.Comparator;
import java.util.List;

public class StreamsDemo {

    public static void launch() {
        var movies = List.of(
                new Movie("a", 10),
                new Movie("b", 20),
                new Movie("c", 30));

        var count = movies.stream().count();
        System.out.println(count);

        var anyMoreThan10Likes = movies.stream().anyMatch(m -> m.getLikes() > 10);
        System.out.println(anyMoreThan10Likes);

        var allMoreThan10Likes = movies.stream().allMatch(m -> m.getLikes() > 10);
        System.out.println(allMoreThan10Likes);

        var noneMoreThan10Likes = movies.stream().noneMatch(m -> m.getLikes() > 10);
        System.out.println(noneMoreThan10Likes);

        var firstMovie = movies.stream().findFirst().get();
        System.out.println(firstMovie.getTitle());

        var anyMovie = movies.stream().findAny().get();
        System.out.println(anyMovie.getTitle());

        var maxLikesMovie = movies.stream().max(Comparator.comparing(Movie::getLikes)).get();
        System.out.println(maxLikesMovie.getTitle());

        var minLikesMovie = movies.stream().min(Comparator.comparing(Movie::getLikes)).get();
        System.out.println(minLikesMovie.getTitle());
    }

}
