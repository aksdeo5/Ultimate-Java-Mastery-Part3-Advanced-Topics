package com.aksdeo5.streams;

import java.util.stream.IntStream;

public class StreamsDemo {

	public static void launch() {
		// IntStream range1to5 = IntStream.range(1, 5);
		// range1to5.forEach(System.out::println);

		IntStream rangeClosed1to5 = IntStream.rangeClosed(1, 5);
		rangeClosed1to5.forEach(System.out::println);
	}

}
