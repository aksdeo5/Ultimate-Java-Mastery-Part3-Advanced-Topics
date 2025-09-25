package com.aksdeo5;

public class App {
    public static void main(String[] args) {
        try {
            ExceptionsDemo.launch();
        } catch (Exception e) {
            System.out.println("An unexpected error occurred.");
        }
    }
}
