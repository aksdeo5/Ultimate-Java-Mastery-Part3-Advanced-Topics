package com.aksdeo5.exceptions;

public class Account {
  private float balance;

  public void deposit(float amount) throws Exception {
    if (amount <= 0) {
      throw new Exception();
    }
  }

  public void withdraw(float amount) throws AccountException {
    if (amount > balance)
      throw new AccountException(new InsufficientBalanceException());
  }
}
