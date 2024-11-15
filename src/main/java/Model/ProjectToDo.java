package Model;

import java.time.LocalDate;
import java.util.Date;

class ProjectToDo extends SimpleToDo {

    public ProjectToDo(String name, Priority priority){
        super(name, priority);
    }

    public ProjectToDo(String name, Priority priority, LocalDate dueDate){
        super(name,priority,dueDate);
    }

}
