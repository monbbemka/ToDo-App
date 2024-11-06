package Model;

import java.util.Date;

public class RecurringProjectToDo extends SimpleToDo{
    private int repetitions;

    public RecurringProjectToDo(String name, Priority priority, int repetitions){
        super(name, priority);
        this.repetitions=repetitions;
    }

    public RecurringProjectToDo(String name, Priority priority, Date dueDate, int repetitions){
        super(name, priority, dueDate);
        this.repetitions=repetitions;
    }
}
