package com.aksdeo5.exceptions;

public class InsufficientBalanceException extends Exception {
  public InsufficientBalanceException() {
    super("Insufficient funds in the account.");
  }

  public InsufficientBalanceException(String message) {
    super(message);
  }
}
