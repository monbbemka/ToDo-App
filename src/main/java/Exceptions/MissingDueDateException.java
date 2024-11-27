package Exceptions;

public class MissingDueDateException extends Exception {

    public MissingDueDateException() {

    }

    public MissingDueDateException(String message) {
        super(message);
    }
}
