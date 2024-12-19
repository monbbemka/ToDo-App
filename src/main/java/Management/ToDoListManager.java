package Management;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.*;


/**
In dieser Klasse befinden sich Verwaltungsmethoden für alle verschieden ToDos,
wie, z.B. löschen, hinzufügen oder bearbeiten. Außerdem werden hier verschiedene Listen erstellt,
auf denen sich die ToDos befinden.
 */

public class ToDoListManager {

    private String name;
    private List<IToDo> todos;
    private static ToDoListManager instance;
    private Map<String,List<IToDo>> mapToDos = new HashMap<>();


    private static final Logger log = LogManager.getLogger(ToDoListManager.class);

    private ToDoListManager(String name) {
        this.name = name;
        this.todos = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addTodo(IToDo todo) {
        log.info("Adding todo: " + todo);
        todos.add(todo);
    }


    public void addToDoMap(String listName, IToDo todo) {
       List<IToDo> todoList = mapToDos.get(listName);
       if(todoList == null) {
           todoList = new ArrayList<>();
           mapToDos.put(listName, todoList);
       }
       todoList.add(todo);
    }

    public List<IToDo> getTodosByName(String listName) {
        return mapToDos.get(listName);
    }

    public static ToDoListManager getInstance() {
        if (instance == null) {
            instance = new ToDoListManager("");
        }
        return instance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void removeTodo(IToDo todo) {
        log.info("Removing todo: " + todo);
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
        log.info("Replacing todo: " + oldTodo + " to " + newTodo);
        todos.remove(oldTodo);
        todos.add(newTodo);
    }

    public void updateToDoRepetitions(IToDo todo, int repetitions) throws InvalidRepetitionsException, InvalidDueDateException {
        /*
        Das Todo war ein SimpleToDo und soll zu einem RecurringToDo werden ODER
        das Todo war ein RecurringToDo und soll zu einem SimpleToDo werden
         */
        if (todo.getRepetitions() == 1 && repetitions > 1 || (todo.getRepetitions() > 1 && repetitions == 1)) {
            //ohne DueDate
            if (todo.getDueDate() == null) {
                this.replaceToDo(todo, ToDoFactory.createToDo(todo.getName(), repetitions, todo.getPriority(), todo.getInterval()));
                //mit DueDate
            } else {
                this.replaceToDo(todo, ToDoFactory.createToDoWithDueDate(todo.getName(), repetitions, todo.getPriority(), todo.getDueDate(), todo.getInterval()));
            }
            //Die Art des Todos bleibt dieselbe
        } else if (todo.getRepetitions() == 1 && repetitions == 1 || (todo.getRepetitions() > 1 && repetitions > 2)) {
            todo.setRepetitions(repetitions);
        } else {
            throw new InvalidRepetitionsException("Repetitions are under one: " + repetitions);
        }
    }

    public void reset(){
        todos.clear();
    }

}

