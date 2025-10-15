package com.aksdeo5.streams;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamsDemo {

    public static void launch() {
        var movies = List.of(
                new Movie("a", 10),
                new Movie("b", 20),
                new Movie("c", 30));

        var list = movies.stream()
                .filter(m -> m.getLikes() > 10)
                .collect(Collectors.toList());
        System.out.println(list);

        var set = movies.stream()
                .filter(m -> m.getLikes() > 10)
                .collect(Collectors.toSet());
        System.out.println(set);

        var map = movies.stream()
                .filter(m -> m.getLikes() > 10)
                .collect(Collectors.toMap(Movie::getTitle, Function.identity()));
        System.out.println(map);

        var sumOfLikesMoreThan10 = movies.stream()
                .filter(m -> m.getLikes() > 10)
                .collect(Collectors.summingInt(Movie::getLikes));
        System.out.println(sumOfLikesMoreThan10);

        var summaryOfLikesMoreThan10 = movies.stream()
                .filter(m -> m.getLikes() > 10)
                .collect(Collectors.summarizingInt(Movie::getLikes));
        System.out.println(summaryOfLikesMoreThan10);

        var moreThan10LikesTitlesCommaSeperated = movies.stream()
                .filter(m -> m.getLikes() > 10)
                .map(Movie::getTitle)
                .collect(Collectors.joining(", "));
        System.out.println(moreThan10LikesTitlesCommaSeperated);
    }

}
