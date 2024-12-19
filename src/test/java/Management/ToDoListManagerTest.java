package Management;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class ToDoListManagerTest {

    private ToDoListManager toDoListManager;
    private IToDo simpleTodo;
    private IToDo recurringTodo;

    private static final Logger log = LogManager.getLogger(ToDoListManagerTest.class);

    @BeforeEach
    void setUp() throws InvalidRepetitionsException {
        log.info("Before each");
        toDoListManager = ToDoListManager.getInstance();
        toDoListManager.getInstance().setName("My ToDo List");
        simpleTodo = ToDoFactory.createToDo("Simple Task",1, Priority.MEDIUM,1);
        recurringTodo = ToDoFactory.createToDo("Recurring Task", 5, Priority.HIGH, 2);
    }

    @AfterEach
    void tearDown() {
        log.info("After each");
        ToDoListManager.getInstance().reset();
    }

    @Test
    void testConstructor() {
        log.info("testConstructor");
        assertEquals("My ToDo List", toDoListManager.getName());
        assertTrue(toDoListManager.getAllTodos().isEmpty());
    }

    @Test
    void testAddTodo() {
        log.info("testAddTodo");
        toDoListManager.addTodo(simpleTodo);
        List<IToDo> todos = toDoListManager.getAllTodos();
        assertEquals(1, todos.size());
        assertTrue(todos.contains(simpleTodo));
    }

    @Test
    void testRemoveTodo() {
        log.info("testRemoveTodo");
        toDoListManager.addTodo(simpleTodo);
        toDoListManager.removeTodo(simpleTodo);
        assertTrue(toDoListManager.getAllTodos().isEmpty());
    }

    @Test
    void testGetAllTodos() {
        log.info("testGetAllTodos");
        toDoListManager.addTodo(simpleTodo);
        toDoListManager.addTodo(recurringTodo);

        List<IToDo> todos = toDoListManager.getAllTodos();
        assertEquals(2, todos.size());
        assertTrue(todos.contains(simpleTodo));
        assertTrue(todos.contains(recurringTodo));
    }

    @Test
    void testCompleteTodo() {
        log.info("testCompleteTodo");
        toDoListManager.addTodo(simpleTodo);
        toDoListManager.completeTodo(simpleTodo);

        assertTrue(simpleTodo.isCompleted());
    }

    @Test
    void testUpdateToDoName() {
        log.info("testUpdateToDoName");
        toDoListManager.addTodo(simpleTodo);
        toDoListManager.updateToDoName(simpleTodo, "Updated Task");

        assertEquals("Updated Task", simpleTodo.getName());
    }

    @Test
    void testUpdateToDoPriority() {
        log.info("testUpdateToDoPriority");
        toDoListManager.addTodo(simpleTodo);
        toDoListManager.updateToDoPriority(simpleTodo, Priority.LOW);

        assertEquals(Priority.LOW, simpleTodo.getPriority());
    }

    @Test
    void testReplaceTodo() {
        log.info("testReplaceTodo");
        toDoListManager.addTodo(simpleTodo);
        toDoListManager.replaceToDo(simpleTodo, recurringTodo);

        List<IToDo> todos = toDoListManager.getAllTodos();
        assertFalse(todos.contains(simpleTodo));
        assertTrue(todos.contains(recurringTodo));
    }

    @Test
    void testUpdateToDoRepetitionsFromSingleToRecurring() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testUpdateToDoRepetitionsFromSingleToRecurring");
        toDoListManager.addTodo(simpleTodo);
        toDoListManager.updateToDoRepetitions(simpleTodo, 3);

        List<IToDo> todos = toDoListManager.getAllTodos();
        assertEquals(1, todos.size(), "The todo list should still contain one todo.");
        IToDo updatedTodo = todos.get(0);
        assertNotSame(simpleTodo, updatedTodo, "The old todo should be replaced by a new one.");
        assertEquals(3, updatedTodo.getRepetitions(), "The new todo should have updated repetitions.");
    }

    @Test
    void testUpdateToDoRepetitionsFromRecurringToSingle() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testUpdateToDoRepetitionsFromRecurringToSingle");
        toDoListManager.addTodo(recurringTodo);
        toDoListManager.updateToDoRepetitions(recurringTodo, 1);

        List<IToDo> todos = toDoListManager.getAllTodos();
        assertEquals(1, todos.size(), "The todo list should still contain one todo.");
        IToDo updatedTodo = todos.get(0);
        assertNotSame(recurringTodo, updatedTodo, "The old todo should be replaced by a new one.");
        assertEquals(1, updatedTodo.getRepetitions(), "The new todo should have updated repetitions.");
    }

    @Test
    void testUpdateToDoRepetitionsInvalid() {
        log.info("testUpdateToDoRepetitionsInvalid");
        toDoListManager.addTodo(simpleTodo);
        assertThrows(InvalidRepetitionsException.class, () -> toDoListManager.updateToDoRepetitions(simpleTodo, 0));

    }
}

