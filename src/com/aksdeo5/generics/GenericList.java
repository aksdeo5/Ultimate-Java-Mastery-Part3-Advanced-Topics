package com.aksdeo5.generics;

@SuppressWarnings("rawtypes")
public class GenericList<E extends Comparable & Cloneable> {
  @SuppressWarnings("unchecked")
  private E[] items = (E[]) new Object[10];
  private int count;

  public void add(E item) {
    items[count++] = item;
  }

  public E get(int index) {
    return items[index];
  }

}
