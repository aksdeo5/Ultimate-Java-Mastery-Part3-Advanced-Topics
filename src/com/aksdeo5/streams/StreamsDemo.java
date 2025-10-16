package com.aksdeo5.streams;

import java.util.List;
import java.util.stream.Collectors;

public class StreamsDemo {

	public static void launch() {
		var movies = List.of(
				new Movie("a", 10, Genre.ACTION),
				new Movie("b", 20, Genre.THRILLER),
				new Movie("c", 30, Genre.THRILLER));

		var partitionedByMoreThan10Likes = movies.stream()
				.collect(Collectors.partitioningBy(m -> m.getLikes() > 10));
		System.out.println(partitionedByMoreThan10Likes);

		var partitionedByMoreThan10LikesListString = movies.stream()
				.collect(Collectors.partitioningBy(m -> m.getLikes() > 10,
						Collectors.mapping(Movie::getTitle, Collectors.joining(", "))));
		System.out.println(partitionedByMoreThan10LikesListString);
	}

}
