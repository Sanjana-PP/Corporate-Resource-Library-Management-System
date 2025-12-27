package com.example.springapp.exception;

public class NoContentException extends RuntimeException{
    public NoContentException(String message)
    {
        super(message);
    }

}