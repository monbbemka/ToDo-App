package Model;

import java.util.Date;

public class ToDoFactory {

    public static IToDo createToDo(ToDoType type, String name, int repetitions, Priority priority){
        if(type==ToDoType.SIMPLE){

        } else if(type==ToDoType.PROJECT){

        } else if(type==ToDoType.RECURRING){

        } else if(type==ToDoType.SUB){

        } else if(type==ToDoType.RECURRINGPROJECT){

        }
        return null;  // CHANGE LATER!!!
    }

    public static IToDo createToDoWithDueDate(ToDoType type, String name, int repetitions, Priority priority, Date dueDate){
        if(type==ToDoType.SIMPLE){

        } else if(type==ToDoType.PROJECT){

        } else if(type==ToDoType.RECURRING){

        } else if(type==ToDoType.SUB){

        } else if(type==ToDoType.RECURRINGPROJECT){

        }
        return null;  // CHANGE LATER!!!
    }

}
