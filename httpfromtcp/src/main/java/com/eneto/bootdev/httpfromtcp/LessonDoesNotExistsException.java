package com.eneto.bootdev.httpfromtcp;

public class LessonDoesNotExistsException extends Exception {
    public LessonDoesNotExistsException(String message) {
        super(message);
    }
}
