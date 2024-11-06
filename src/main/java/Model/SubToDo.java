package Model;

import java.util.Date;

class SubToDo extends SimpleToDo{

    public SubToDo(String name, Priority priority){
        super(name, priority);
    }

    public SubToDo(String name, Priority priority, Date dueDate){
        super(name,priority,dueDate);
    }

}

