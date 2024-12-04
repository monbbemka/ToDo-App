package Exceptions;

public class InvalidDueDateException extends Exception {

    public InvalidDueDateException() {

    }

    public InvalidDueDateException(String message) {
        super(message);
    }
}
