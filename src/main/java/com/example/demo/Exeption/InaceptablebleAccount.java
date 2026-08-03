package com.example.demo.Exeption;

public class InaceptablebleAccount extends RuntimeException {
    public InaceptablebleAccount(String message) {
        super(message);
    }
}
