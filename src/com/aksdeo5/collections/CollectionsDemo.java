package com.aksdeo5.collections;

import java.util.ArrayDeque;
import java.util.Queue;

public class CollectionsDemo {

  public static void launch() {
    Queue<String> queue = new ArrayDeque<>();

    // Throws exception if capacity restricted queue is full.
    queue.add("a");
    queue.add("b");
    queue.add("c");

    // Returns false if capacity restricted queue is full.
    queue.offer("d");

    // // Throws exception if the queue is empty.
    // String front = queue.element();
    // System.out.println(front);

    // // Returns null if the queue is empty.
    // String front = queue.peek();
    // System.out.println(front);

    // // Throws exception if the queue is empty.
    // String dequeued = queue.remove();
    // System.out.println(dequeued);

    // Returns null if the queue is empty.
    String dequeued = queue.poll();
    System.out.println(dequeued);

    System.out.println(queue);
  }

}
