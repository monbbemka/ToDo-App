package Model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.Date;

public class ToDoFactory {

    private static final Logger log = LogManager.getLogger(ToDoFactory.class);

    public static IToDo createToDo(String name, int repetitions, Priority priority, int interval){
        if(repetitions==1 ){
            return new SimpleToDo(name, priority);
        } else if(repetitions>1){
            return new RecurringToDo(name, priority, repetitions,interval);
        }
        return null;  // CHANGE LATER!!!
    }

    public static IToDo createToDoWithDueDate(String name, int repetitions, Priority priority, LocalDate dueDate, int interval){
        if(repetitions==1){
            return new SimpleToDo(name, priority, dueDate);
        } else if(repetitions>1){
            return new RecurringToDo(name, priority, dueDate, repetitions, interval);
        }
        return null;  // CHANGE LATER!!!
    }

}
