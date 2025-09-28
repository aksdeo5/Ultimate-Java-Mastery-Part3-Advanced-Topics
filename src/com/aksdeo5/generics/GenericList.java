package com.aksdeo5.generics;

public class GenericList<E extends Comparable<? super E> & Cloneable> {
  private Object[] items = new Object[10];
  private int count;

  public void add(E item) {
    items[count++] = item;
  }

  @SuppressWarnings("unchecked")
  public E get(int index) {
    return (E) items[index];
  }
}
