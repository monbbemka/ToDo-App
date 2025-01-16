package Model;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.Date;

/**
 * In dieser Klasse werden unsere ToDos zentral erzeugt.
 */
public class ToDoFactory {

    private static final Logger log = LogManager.getLogger(ToDoFactory.class);

    /**
     * Diese Methode erzeugt ToDos ohne Fälligkeitsdatum.
     *
     * @param name Name des ToDos
     * @param repetitions Anzahl der Wiederholungen
     * @param priority Priorität des ToDos
     * @param interval Abstand zwischen den Wiederholungen
     * @return Das erstellte ToDo-Objekt
     * @throws InvalidRepetitionsException Wird geworfen, wenn die repetitions < 1
     */
    public static IToDo createToDo(String name, int repetitions, Priority priority, int interval) throws InvalidRepetitionsException {
        checkParameters(name, interval);
        // SimpleToDo wird erzeugt
        if(repetitions==1 ){
            log.info("Creating a new SimpleToDo with parameters name: " + name + ", repetitions: " + repetitions + ", priority: " + priority);
            return new SimpleToDo(name, priority);
        //RecurringToDo wird erzeugt
        } else if(repetitions>1){
            log.info("Creating a new RecurringToDo with parameters name: " + name + ", repetitions: " + repetitions +  ", priority: " + priority + ", interval: " + interval);
            return new RecurringToDo(name, priority, repetitions,interval);
        }
        log.error("Invalid number of repetitions:" + repetitions);
        throw new InvalidRepetitionsException("Invalid number of repetitions: " + repetitions);
    }

    /**
     * Diese Methode erzeugt ToDos mit Fälligkeitsdatum.
     *
     * @param name Name des ToDos
     * @param repetitions Anzahl der Wiederholungen
     * @param priority Priorität des ToDos
     * @param dueDate Fälligkeitsdatum des ToDos
     * @param interval Abstand zwischen den Wiederholungen
     * @return Das erstellte ToDo-Objekt
     * @throws InvalidRepetitionsException Wird geworfen, wenn die repetitions < 1
     */
    public static IToDo createToDoWithDueDate(String name, int repetitions, Priority priority, LocalDate dueDate, int interval) throws InvalidRepetitionsException, InvalidDueDateException {
        checkParametersWithDueDate(name, interval, dueDate);
        //SimpleToDo wird erstellt
        if(repetitions==1){
            log.info("Creating a new SimpleToDo with a due Date and the parameters name: " + name + ", repetitions: " + repetitions + ", priority: " + priority + ", dueDate: " + dueDate);
            return new SimpleToDo(name, priority, dueDate);
        //RecurringToDo wird erstellt
        } else if(repetitions>1){
            log.info("Creating a new RecurringToDo with a due Date and the parameters name: " + name + ", repetitions: " + repetitions + ", priority: " + priority + ", dueDate: " + dueDate + ", interval: " + interval);
            return new RecurringToDo(name, priority, dueDate, repetitions, interval);
        }
        log.error("Invalid number of repetitions: " + repetitions);
        throw new InvalidRepetitionsException("Invalid number of repetitions: " + repetitions);
    }

    /**
     * Diese Methode prüft, ob gültige Parameter in der createTodo-Methode eingesetzt werden.
     * Wenn Name oder Intervall ungültig sind, wird eine Exception geworfen.
     * @param name Name des ToDos
     * @param interval Abstand zwischen den Wiederholungen
     * @throws IllegalArgumentException Wird geworfen, wenn kein Name angegeben wird oder wenn Interval < 1
     */
    private static void checkParameters(String name, int interval){
        if(name==null || name.isEmpty()){
            log.error("Name cannot be empty");
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if(interval<1){
            log.error("Interval cannot be less than 1");
            throw new IllegalArgumentException("Interval cannot be less than 1: " + interval);
        }
    }

    /**
     * Diese Methode prüft, ob gültige Parameter in der createTodoWithDueDate-Methode eingesetzt werden.
     * Wenn Name oder Intervall ungültig sind, wird eine Exception geworfen.
     * @param name Name des ToDos
     * @param interval Abstand zwischen den Wiederholungen
     * @param dueDate Fälligkeitsdatum des ToDos
     * @throws IllegalArgumentException Wird geworfen, wenn kein Name angegeben wird oder wenn Interval < 1
     * @throws InvalidDueDateException Wird geworfen, wenn das DueDate in der Vergangenheit liegt.
     */
    private static void checkParametersWithDueDate(String name, int interval, LocalDate dueDate) throws InvalidDueDateException {
        if(name==null || name.isEmpty()){
            log.error("Name cannot be empty");
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if(interval<1){
            log.error("Interval cannot be less than 1: " + interval);
            throw new IllegalArgumentException("Interval cannot be less than 1: " + interval);
        }
        if(dueDate==null || dueDate.isBefore(LocalDate.now())){
            log.error("Due Date: " + dueDate + " is invalid.");
            throw new InvalidDueDateException("Due Date: " + dueDate + " is invalid.");
        }
    }
}
