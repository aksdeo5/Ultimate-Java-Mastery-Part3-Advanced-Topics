package com.aksdeo5;

public class Account {
  private float balance;

  public void deposit(float amount) throws Exception {
    if (amount <= 0) {
      throw new Exception();
    }
  }

  public void withdraw(float amount) throws InsufficientBalanceException {
    if (amount > balance) {
      throw new InsufficientBalanceException();
    }
  }
}
