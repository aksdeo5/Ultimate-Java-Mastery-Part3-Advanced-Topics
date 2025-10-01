package com.aksdeo5.generics;

import java.util.Iterator;

public class GenericList<E> implements Iterable<E> {
  @SuppressWarnings("unchecked")
  private E[] items = (E[]) new Object[10];
  private int count;

  public void add(E item) {
    items[count++] = item;
  }

  public E get(int index) {
    return items[index];
  }

  @Override
  public Iterator<E> iterator() {
    return new ListIterator();
  }

  private class ListIterator implements Iterator<E> {
    private int next;

    @Override
    public boolean hasNext() {
      return next < count;
    }

    @Override
    public E next() {
      return items[next++];
    }
  }
}
