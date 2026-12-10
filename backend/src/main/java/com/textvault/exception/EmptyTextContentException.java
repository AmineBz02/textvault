package com.textvault.exception;
public class EmptyTextContentException extends RuntimeException {

    public EmptyTextContentException() {
        super("Text content cannot be empty");
    }
}