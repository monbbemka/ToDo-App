package Model;

import java.util.Date;

class SimpleToDo implements IToDo{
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

    @Override
    public String getName(){
        return name;
    }

    @Override
    public int getRepetitions(){
        return 1;
    }

    @Override
    public boolean isCompleted(){
        return completed;
    }

    @Override
    public void complete(){
        completed=true;
    }

    @Override
    public void setName(String name){
        this.name = name;
    }

    @Override
    public Priority getPriority(){
        return priority;
    }

    @Override
    public void setPriority(Priority priority){
        this.priority=priority;
    }


}
