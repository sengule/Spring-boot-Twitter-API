package com.example.user_service.exception.types;

public class DatabaseException extends RuntimeException {
    public DatabaseException(String message) {
        super(message);
    }
}