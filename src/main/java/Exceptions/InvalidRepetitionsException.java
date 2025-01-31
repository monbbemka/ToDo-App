package Exceptions;

/**
 * Die InvalidRepetitionsException wird immer geworfen, wenn die Wiederholungsanzahl (repetitions) unter 1 ist.
 */
public class InvalidRepetitionsException extends Exception {


    public InvalidRepetitionsException(){

    }

    public InvalidRepetitionsException(String message) {
        super(message);
    }

}
