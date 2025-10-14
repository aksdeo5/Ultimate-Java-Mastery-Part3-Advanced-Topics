package com.aksdeo5.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Stream;

public class StreamsDemo {

  @SuppressWarnings("unused")
  public static void launch() {
    Collection<Integer> collection = new ArrayList<>();
    var collectionStream = collection.stream();

    int[] array = new int[0];
    var arrayStream = Arrays.stream(array);

    var arbitariesStream = Stream.of(1, 2, 3);

    var randomNumberStream = Stream.generate(() -> Math.random());
    randomNumberStream
        .limit(3)
        .forEach(n -> System.out.println(n));

    var iterateFrom1Stream = Stream.iterate(1, n -> n + 1);
    iterateFrom1Stream
        .limit(3)
        .forEach(n -> System.out.println(n));
  }

}
