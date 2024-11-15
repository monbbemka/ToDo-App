package Model;

import java.time.LocalDate;
import java.util.Date;

class SubToDo extends SimpleToDo{

    public SubToDo(String name, Priority priority){
        super(name, priority);
    }

    public SubToDo(String name, Priority priority, LocalDate dueDate){
        super(name,priority,dueDate);
    }

}

