package Model;

import java.util.Date;

class SimpleToDo {
    private String name;
    private Date dueDate;
    private boolean completed;
    private Priority priority;


    public SimpleToDo(String name, Priority priority){
        this.name = name;
        this.priority=priority;
        completed=false;
    }

    public SimpleToDo(String name, Priority priority, Date dueDate){
        this.name = name;
        this.priority=priority;
        completed=false;
        this.dueDate=dueDate;
    }


}
