package com.re.hackathong.ss12bt4.exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Long id) {
        super("Student not found with ID: " + id);
    }

    public StudentNotFoundException(String message) {
        super(message);
    }
}

