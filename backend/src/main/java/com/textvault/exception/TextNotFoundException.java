package com.textvault.exception;

public class TextNotFoundException extends RuntimeException {

    public TextNotFoundException(Long id) {
        super("Text with ID " + id + " was not found");
    }
}
