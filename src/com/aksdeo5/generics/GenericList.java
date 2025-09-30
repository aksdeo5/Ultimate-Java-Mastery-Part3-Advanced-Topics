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
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'iterator'");
  }
}
