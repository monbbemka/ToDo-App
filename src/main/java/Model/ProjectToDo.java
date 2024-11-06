package Model;

import java.util.Date;

class ProjectToDo extends SimpleToDo {

    public ProjectToDo(String name, Priority priority){
        super(name, priority);
    }

    public ProjectToDo(String name, Priority priority, Date dueDate){
        super(name,priority,dueDate);
    }

}
