package com.aksdeo5.streams;

import java.util.List;
import java.util.stream.Collectors;

public class StreamsDemo {

	public static void launch() {
		var movies = List.of(
				new Movie("a", 10, Genre.ACTION),
				new Movie("b", 20, Genre.THRILLER),
				new Movie("c", 30, Genre.THRILLER));

		var moviesByGenre = movies.stream()
				.collect(Collectors.groupingBy(Movie::getGenre));
		System.out.println(moviesByGenre);

		var movieSetsByGenre = movies.stream()
				.collect(Collectors.groupingBy(Movie::getGenre, Collectors.toSet()));
		System.out.println(movieSetsByGenre);

		var countsByGenre = movies.stream()
				.collect(Collectors.groupingBy(Movie::getGenre, Collectors.counting()));
		System.out.println(countsByGenre);

		var titleListStringByGenre = movies.stream()
				.collect(Collectors.groupingBy(Movie::getGenre, Collectors.mapping(Movie::getTitle, Collectors.joining(", "))));
		System.out.println(titleListStringByGenre);
	}

}
