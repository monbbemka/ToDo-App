package Exceptions;

/**
 * Die Exception wird immer geworfen, wenn ein Fälligkeitsdatum in der Vergangenheit liegt.
 * Es handelt sich um eine unchecked Exception, da es in der GUI logische Constraints gibt, die
 * die Eingabe vergangener Daten verhindern.
 */
public class InvalidDueDateException extends RuntimeException {

    public InvalidDueDateException() {

    }

    public InvalidDueDateException(String message) {
        super(message);
    }

}
