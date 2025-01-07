package Model;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.Date;

public class ToDoFactory {

    private static final Logger log = LogManager.getLogger(ToDoFactory.class);

    public static IToDo createToDo(String name, int repetitions, Priority priority, int interval) throws InvalidRepetitionsException {
        checkParameters(name, interval);
        if(repetitions==1 ){
            log.info("Creating a new SimpleToDo with parameters name: " + name + ", repetitions: " + repetitions + ", priority: " + priority);
            return new SimpleToDo(name, priority);
        } else if(repetitions>1){
            log.info("Creating a new RecurringToDo with parameters name: " + name + ", repetitions: " + repetitions +  ", priority: " + priority + ", interval: " + interval);
            return new RecurringToDo(name, priority, repetitions,interval);
        }
        log.error("Invalid number of repetitions:" + repetitions);
        throw new InvalidRepetitionsException("Invalid number of repetitions: " + repetitions);
    }

    public static IToDo createToDoWithDueDate(String name, int repetitions, Priority priority, LocalDate dueDate, int interval) throws InvalidRepetitionsException, InvalidDueDateException {
        checkParametersWithDueDate(name, interval, dueDate);
        if(repetitions==1){
            log.info("Creating a new ToDo with a due Date and the parameters name: " + name + ", repetitions: " + repetitions + ", priority: " + priority + ", dueDate: " + dueDate);
            return new SimpleToDo(name, priority, dueDate);
        } else if(repetitions>1){
            log.info("Creating a new ToDo with a due Date and the parameters name: " + name + ", repetitions: " + repetitions + ", priority: " + priority + ", dueDate: " + dueDate + ", interval: " + interval);
            return new RecurringToDo(name, priority, dueDate, repetitions, interval);
        }
        log.error("Invalid number of repetitions: " + repetitions);
        throw new InvalidRepetitionsException("Invalid number of repetitions: " + repetitions);
    }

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
