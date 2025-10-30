package com.LibraryManagementSystem.ManagementSystem.exceptionHandling;

public class ErrorMessage {

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private String message;

    public ErrorMessage(String message) {
        this.message=message;
    }
}
