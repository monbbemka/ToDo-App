package Model;

public class ToDoFactory {

    public static IToDo createInstance(ToDoType type, String name, int repetitions, Priority priority){
        if(type==ToDoType.SIMPLE){

        } else if(type==ToDoType.PROJECT){

        } else if(type==ToDoType.RECURRING){

        } else if(type==ToDoType.SUB){

        }
        return null;  // CHANGE LATER!!!
    }

}
