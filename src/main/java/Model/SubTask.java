package Model;

import java.util.Date;

class SubTask extends SimpleToDo{

    public SubTask(String name, Priority priority){
        super(name, priority);
    }

    public SubTask(String name, Priority priority, Date dueDate){
        super(name,priority,dueDate);
    }

}

