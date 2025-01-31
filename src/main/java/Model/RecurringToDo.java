package Model;

import Exceptions.InvalidDueDateException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class RecurringToDo extends SimpleToDo{


    private static final Logger log = LogManager.getLogger(RecurringToDo.class);

    /**
     * Konstruktor von RecurringToDo ohne DueDate. Die Überprüfung der Werte findet nur in der
     * ToDoFactory statt, da dort alle Objekte erstellt werden.
     * @param name Name des ToDos
     * @param priority Priorität des ToDos
     * @param repetitions Wiederholungsanzahl
     * @param interval Abstand zwischen den Wiederholungen
     *
     */
    public RecurringToDo(String name, Priority priority, int repetitions, int interval){
        super(name, priority);
        this.setRepetitions(repetitions);
        this.setInterval(interval);
    }

    /**
     * Konstruktor von RecurringToDo mit DueDate. Die Überprüfung der Werte findet nur in der
     * ToDoFactory statt, da dort alle Objekte erstellt werden.
     * @param name Name des ToDos
     * @param priority Priorität des ToDos
     * @param dueDate Fälligkeitsdatum des ToDos
     * @param repetitions Wiederholungsanzahl
     * @param interval Abstand zwischen den Wiederholungen
     *
     */
    public RecurringToDo(String name, Priority priority, LocalDate dueDate, int repetitions, int interval){
        super(name, priority, dueDate);
        this.setRepetitions(repetitions);
        this.setInterval(interval);
    }


    /**
     * Gibt den Typ bzw. die Klasse eines ToDos als String zurück.
     * @return "RecurringToDo" bei allen Objekten aus RecurringToDo.
     */
    @Override
    public String getType(){
        return "RecurringToDo";
    }



}
