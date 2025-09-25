package com.aksdeo5;

public class Account {
  public void deposit(float amount) throws Exception {
    if (amount <= 0) {
      throw new Exception();
    }
  }
}
