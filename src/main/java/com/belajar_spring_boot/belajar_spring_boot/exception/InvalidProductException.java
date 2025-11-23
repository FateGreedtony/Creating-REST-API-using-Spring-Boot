package com.belajar_spring_boot.belajar_spring_boot.exception;

public class InvalidProductException extends RuntimeException {
    public InvalidProductException(String message) {
        super(message);
    }
}
