package Management;

import Model.IToDo;
import Model.Priority;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


/**
In dieser Klasse befinden sich Verwaltungsmethoden für alle verschieden ToDos,
wie, z.B. löschen, hinzufügen oder bearbeiten. Außerdem werden hier verschiedene Listen erstellt,
auf denen sich die ToDos befinden.
 */

public class ToDoList {

    private String name;
    private List<IToDo> todos;

    public ToDoList(String name) {
        this.name = name;
        this.todos = new LinkedList<>();
    }

    public String getName() {
        return name;
    }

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

    public void replaceToDo(IToDo oldTodo, IToDo newTodo){
        todos.remove(oldTodo);
        todos.add(newTodo);
    }

    /*public void updateToDoRepetitions(IToDo todo, int repetitions){
        todo.setRepetitions(repetitions);

    } in setRepetitions neues Objekt erzeugen, hier hinzufügen und altes löschen
    */
}
