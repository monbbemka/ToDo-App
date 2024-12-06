package Management;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class ToDoListTest {

    private ToDoList toDoList;
    private IToDo simpleTodo;
    private IToDo recurringTodo;

    private static final Logger log = LogManager.getLogger(ToDoListTest.class);

    @BeforeEach
    void setUp() throws InvalidRepetitionsException {
        log.info("Before each");
        toDoList = new ToDoList("My ToDo List");
        simpleTodo = ToDoFactory.createToDo("Simple Task",1, Priority.MEDIUM,1);
        recurringTodo = ToDoFactory.createToDo("Recurring Task", 5, Priority.HIGH, 2);
    }

    @Test
    void testConstructor() {
        log.info("testConstructor");
        assertEquals("My ToDo List", toDoList.getName());
        assertTrue(toDoList.getAllTodos().isEmpty());
    }

    @Test
    void testAddTodo() {
        log.info("testAddTodo");
        toDoList.addTodo(simpleTodo);
        List<IToDo> todos = toDoList.getAllTodos();
        assertEquals(1, todos.size());
        assertTrue(todos.contains(simpleTodo));
    }

    @Test
    void testRemoveTodo() {
        log.info("testRemoveTodo");
        toDoList.addTodo(simpleTodo);
        toDoList.removeTodo(simpleTodo);
        assertTrue(toDoList.getAllTodos().isEmpty());
    }

    @Test
    void testGetAllTodos() {
        log.info("testGetAllTodos");
        toDoList.addTodo(simpleTodo);
        toDoList.addTodo(recurringTodo);

        List<IToDo> todos = toDoList.getAllTodos();
        assertEquals(2, todos.size());
        assertTrue(todos.contains(simpleTodo));
        assertTrue(todos.contains(recurringTodo));
    }

    @Test
    void testCompleteTodo() {
        log.info("testCompleteTodo");
        toDoList.addTodo(simpleTodo);
        toDoList.completeTodo(simpleTodo);

        assertTrue(simpleTodo.isCompleted());
    }

    @Test
    void testUpdateToDoName() {
        log.info("testUpdateToDoName");
        toDoList.addTodo(simpleTodo);
        toDoList.updateToDoName(simpleTodo, "Updated Task");

        assertEquals("Updated Task", simpleTodo.getName());
    }

    @Test
    void testUpdateToDoPriority() {
        log.info("testUpdateToDoPriority");
        toDoList.addTodo(simpleTodo);
        toDoList.updateToDoPriority(simpleTodo, Priority.LOW);

        assertEquals(Priority.LOW, simpleTodo.getPriority());
    }

    @Test
    void testReplaceTodo() {
        log.info("testReplaceTodo");
        toDoList.addTodo(simpleTodo);
        toDoList.replaceToDo(simpleTodo, recurringTodo);

        List<IToDo> todos = toDoList.getAllTodos();
        assertFalse(todos.contains(simpleTodo));
        assertTrue(todos.contains(recurringTodo));
    }

    @Test
    void testUpdateToDoRepetitionsFromSingleToRecurring() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testUpdateToDoRepetitionsFromSingleToRecurring");
        toDoList.addTodo(simpleTodo);
        toDoList.updateToDoRepetitions(simpleTodo, 3);

        List<IToDo> todos = toDoList.getAllTodos();
        assertEquals(1, todos.size(), "The todo list should still contain one todo.");
        IToDo updatedTodo = todos.get(0);
        assertNotSame(simpleTodo, updatedTodo, "The old todo should be replaced by a new one.");
        assertEquals(3, updatedTodo.getRepetitions(), "The new todo should have updated repetitions.");
    }

    @Test
    void testUpdateToDoRepetitionsFromRecurringToSingle() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testUpdateToDoRepetitionsFromRecurringToSingle");
        toDoList.addTodo(recurringTodo);
        toDoList.updateToDoRepetitions(recurringTodo, 1);

        List<IToDo> todos = toDoList.getAllTodos();
        assertEquals(1, todos.size(), "The todo list should still contain one todo.");
        IToDo updatedTodo = todos.get(0);
        assertNotSame(recurringTodo, updatedTodo, "The old todo should be replaced by a new one.");
        assertEquals(1, updatedTodo.getRepetitions(), "The new todo should have updated repetitions.");
    }

    @Test
    void testUpdateToDoRepetitionsInvalid() {
        log.info("testUpdateToDoRepetitionsInvalid");
        toDoList.addTodo(simpleTodo);
        assertThrows(InvalidRepetitionsException.class, () -> toDoList.updateToDoRepetitions(simpleTodo, 0));

    }
}

