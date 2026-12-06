package ru.urfu.student.kinetics.exception;

public class DuplicateBodyException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DuplicateBodyException(String message) {
        super(message);
    }
}
