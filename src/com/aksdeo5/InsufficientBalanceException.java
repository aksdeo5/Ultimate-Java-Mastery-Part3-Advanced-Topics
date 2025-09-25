package com.aksdeo5;

public class InsufficientBalanceException extends Exception {
  public InsufficientBalanceException() {
    super("Insufficient funds in the account.");
  }

  public InsufficientBalanceException(String message) {
    super(message);
  }
}
