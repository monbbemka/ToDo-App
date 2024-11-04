package Management;

import ToDo.IToDo;
import ToDo.Priority;

import java.util.ArrayList;
import java.util.List;


/*
In dieser Klasse befinden sich Verwaltungsmethoden für alle verschieden ToDos,
wie z.B. löschen, hinzufügen oder bearbeiten
 */
public class ToDoManager {
    private List<IToDo> todos = new ArrayList<>();

    public void addTodo(IToDo todo) {
        todos.add(todo);
    }

    public void removeTodo(IToDo todo) {
        todos.remove(todo);
    }

    public List<IToDo> getAllTodos() {
        return todos;
    }

    public void completeTodo(IToDo todo) {
        todo.complete();
    }

    public void updateToDoName(IToDo todo, String name){
        todo.setName(name);
    }

    public void updateToDoPriority(IToDo todo, Priority priority){
        todo.setPriority(priority);
    }

    public void updateToDoRepetitions(IToDo todo, int repetitions){
        todo.setRepetitions(repetitions);
    }

}
