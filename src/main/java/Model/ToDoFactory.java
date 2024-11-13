package Model;

import java.util.Date;

public class ToDoFactory {

    public static IToDo createToDo(String name, int repetitions, Priority priority){
        if(repetitions==1 ){
            return new SimpleToDo(name, priority);
        } else if(repetitions>1){
            return new RecurringToDo(name, priority, repetitions);
        }
        return null;  // CHANGE LATER!!!
    }

    public static IToDo createToDoWithDueDate(String name, int repetitions, Priority priority, Date dueDate){
        if(repetitions==1){
            return new SimpleToDo(name, priority, dueDate);
        } else if(repetitions>1){
            return new RecurringToDo(name, priority, dueDate, repetitions);
        }
        return null;  // CHANGE LATER!!!
    }

}
