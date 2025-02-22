package ManagementTest;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Management.ToDoListManager;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class ToDoListManagerTest {

    private ToDoListManager manager;
    private IToDo simpleTodo;
    private IToDo recurringTodo;

    private static final Logger log = LogManager.getLogger(ToDoListManagerTest.class);

    @BeforeEach
    void setUp() throws InvalidRepetitionsException {
        log.info("Before each");
        manager = ToDoListManager.getInstance();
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
        assertNotNull(manager);
        assertNotNull(manager.getAllTodos()); // Liste aller ToDos soll initialisiert sein
        assertTrue(manager.getAllTodos().isEmpty()); // Liste aller ToDos soll leer sein

        Map<String, List<IToDo>> mapToDos = manager.getMap();
        assertNotNull(mapToDos); // Map soll initialisiert sein
        assertNotNull(manager.getToDosByName("All ToDos")); // Liste mit Name "All ToDos" soll in der Map sein
        assertTrue(manager.getToDosByName("All ToDos").isEmpty()); // Map soll leer sein
    }


    @Test
    public void testSingletonBehavior() {
        // Erstelle zweimal die Instanz
        ToDoListManager firstInstance = ToDoListManager.getInstance();
        ToDoListManager secondInstance = ToDoListManager.getInstance();

        assertSame(firstInstance, secondInstance, "ToDoListManager should follow singleton behavior (same instance).");
    }

    @Test
    void testAddToDoMap_NewCategory() {
        manager.addToDoMap("Work", simpleTodo);

        List<IToDo> todos = manager.getToDosByName("Work");
        assertNotNull(todos); // Liste mit Key "Work" ist nicht null
        assertEquals(1, todos.size()); // Liste enthält ein Element
        assertEquals(simpleTodo, todos.get(0)); // Element an erster Stelle
    }

    @Test
    void testAddToDoMap_ExistingCategory() {
        manager.addToDoMap("Work", simpleTodo);

        manager.addToDoMap("Work", recurringTodo);
        List<IToDo> todos = manager.getToDosByName("Work");

        assertEquals(2, todos.size());
        // Liste soll beide ToDos enthalten
        assertTrue(todos.contains(simpleTodo));
        assertTrue(todos.contains(recurringTodo));
    }

    @Test
    void testGetToDosByName() {
        manager.addToDoMap("Work", recurringTodo);
        List<IToDo> todos = manager.getToDosByName("Work");
        //Liste existiert und enthält ToDo
        assertNotNull(todos);
        assertEquals(1, todos.size());
        assertEquals(recurringTodo, todos.get(0));
    }

    @Test
    void testGetToDosByName_NonExistingCategory() {
        assertEquals(new ArrayList<>(), manager.getToDosByName("NonExistentCategory"));
    }

    @Test
    void testRemoveToDo() {
        manager.addToDoMap("Personal", simpleTodo);

        manager.removeToDo(simpleTodo);
        assertFalse(manager.getAllTodos().contains(simpleTodo));
        assertFalse(manager.getToDosByName("Personal").contains(simpleTodo));
    }


    @Test
    void testRemoveKey(){
        manager.addToDoMap("Work", simpleTodo);
        assertTrue(manager.getToDosByName("Work").contains(simpleTodo));
        assertNotNull(manager.getToDosByName("Work"));
        manager.removeKey("Work");
        //Key soll nicht mehr existieren
        assertEquals(new ArrayList<>(), manager.getToDosByName("Work"));
    }

    @Test
    void testGetAllTodos() {
        log.info("testGetAllTodos");
        manager.addToDoMap("Work", simpleTodo);
        manager.addToDoMap("School", recurringTodo);

        List<IToDo> todos = manager.getAllTodos();
        assertEquals(2, todos.size()); // Enthält beide ToDos
        assertTrue(todos.contains(simpleTodo));
        assertTrue(todos.contains(recurringTodo));
    }

    @Test
    void testCompleteToDo() {
        log.info("testCompleteTodo");
        manager.addToDoMap("Work", simpleTodo);
        manager.completeToDo(simpleTodo);

        assertTrue(simpleTodo.isCompleted());
    }

    @Test
    void testUncompleteToDo() {
        log.info("testUncompleteTodo");
        manager.addToDoMap("Work", simpleTodo);
        manager.uncompleteToDo(simpleTodo);

        assertFalse(simpleTodo.isCompleted());
    }

    @Test
    void testUpdateToDoName() {
        log.info("testUpdateToDoName");
        manager.addToDoMap("Work", simpleTodo);
        manager.updateToDoName(simpleTodo, "Updated Task");

        assertEquals("Updated Task", simpleTodo.getName());
    }

    @Test
    void testUpdateToDoPriority() {
        log.info("testUpdateToDoPriority");
        manager.addToDoMap("Work", simpleTodo);
        manager.updateToDoPriority(simpleTodo, Priority.LOW);

        assertEquals(Priority.LOW, simpleTodo.getPriority());
    }

    @Test
    void testUpdateToDoDueDateValid() throws InvalidDueDateException {
        log.info("testUpdateToDoDueDate");
        manager.addToDoMap("Work", simpleTodo);
        manager.updateToDoDueDate(simpleTodo, LocalDate.now().plusDays(3));

        assertEquals(LocalDate.now().plusDays(3), simpleTodo.getDueDate());
    }

    @Test
    void testUpdateToDoDueDateInvalid() {
        LocalDate pastDate = LocalDate.now().minusDays(1);
        manager.addToDoMap("Work", simpleTodo);

        //DueDate in Vergangenheit
        assertThrows(InvalidDueDateException.class, () -> manager.updateToDoDueDate(simpleTodo, pastDate));
    }

    @Test
    void testUpdateToDoInterval_ValidInterval() throws InvalidRepetitionsException {
        manager.addToDoMap("Work", simpleTodo);
        manager.addToDoMap("Work", recurringTodo);
        manager.updateToDoInterval(simpleTodo, 5);
        manager.updateToDoInterval(recurringTodo, 5);

        //simpleTodo bleibt bei interval=1
        assertEquals(1, simpleTodo.getInterval());
        //Intervall bei recurringTodo ändert sich
        assertEquals(5, recurringTodo.getInterval());
    }

    @Test
    void testUpdateToDoInterval_InvalidInterval() throws InvalidRepetitionsException {
        manager.addToDoMap("Work", recurringTodo);
        manager.addToDoMap("Work", simpleTodo);
        // Intervall kleiner 1
        assertThrows(IllegalArgumentException.class, () -> manager.updateToDoInterval(recurringTodo, -1));
        manager.updateToDoInterval(simpleTodo, -1);

        //SimpleTodo soll Intervall eins behalten, da es sich nicht wiederholen kann
        assertEquals(1, simpleTodo.getInterval());
    }

    @Test
    void testReplaceToDo() {
        manager.addToDoMap("Work", simpleTodo);

        manager.replaceToDo(simpleTodo, recurringTodo);
        List<IToDo> todos = manager.getToDosByName("Work");

        assertEquals(1, todos.size());
        assertEquals(recurringTodo, todos.get(0));
        assertEquals(recurringTodo, manager.getAllTodos().get(0));
    }


    @Test
    void testUpdateToDoRepetitionsFromSingleToRecurring() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testUpdateToDoRepetitionsFromSingleToRecurring");
        manager.addToDoMap("Work", simpleTodo);
        manager.updateToDoRepetitions(simpleTodo, 3);

        List<IToDo> todos = manager.getAllTodos();

        assertEquals(1, todos.size()); //Liste enthält immernoch ein Todo
        IToDo updatedTodo = todos.get(0);
        assertEquals("RecurringToDo", updatedTodo.getType()); // Soll Typ RecurringToDo sein
        assertNotSame(simpleTodo, updatedTodo); //Das alte ToDo soll von einem Neuen ersetzt werden
        assertEquals(3, updatedTodo.getRepetitions()); // Todo hat gewünschte Wiederholungsanzahl
    }

    @Test
    void testUpdateToDoRepetitionsFromRecurringToSingle() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testUpdateToDoRepetitionsFromRecurringToSingle");
        manager.addToDoMap("School", recurringTodo);
        manager.updateToDoRepetitions(recurringTodo, 1);

        List<IToDo> todos = manager.getAllTodos();
        assertEquals(1, todos.size()); // Liste enthält ein ToDo
        IToDo updatedTodo = todos.get(0);
        assertEquals("SimpleToDo", updatedTodo.getType()); // Soll Typ SimpleToDo sein
        assertNotSame(recurringTodo, updatedTodo);
        assertEquals(1, updatedTodo.getRepetitions()); // Geänderte Wiederholungen
    }

    @Test
    void testUpdateToDoRepetitionsNoTypeChange() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testUpdateToDoRepetitionsNoTypeChange");
        manager.addToDoMap("School", recurringTodo);
        manager.updateToDoRepetitions(recurringTodo, 100);

        List<IToDo> todos = manager.getAllTodos();
        assertEquals(1, todos.size()); // Liste enthält ein ToDo
        IToDo updatedTodo = todos.get(0);
        assertEquals("RecurringToDo", updatedTodo.getType()); // Soll Typ RecurringToDo bleiben
        assertEquals(100, updatedTodo.getRepetitions()); // Geänderte Wiederholungen
    }

    @Test
    void testUpdateToDoRepetitionsInvalid() {
        log.info("testUpdateToDoRepetitionsInvalid");
        manager.addToDoMap("School", simpleTodo);
        // Repetitions < 0
        assertThrows(InvalidRepetitionsException.class, () -> manager.updateToDoRepetitions(simpleTodo, 0));
    }

    @Test
    public void testSortPriority() throws InvalidRepetitionsException {
        IToDo highPrio = ToDoFactory.createToDo("Study", 3, Priority.HIGH, 1);
        IToDo mediumPrio = ToDoFactory.createToDo("Clean", 1, Priority.MEDIUM, 1);
        IToDo lowPrio = ToDoFactory.createToDo("Workout", 5, Priority.LOW, 4);
        IToDo noPrio = ToDoFactory.createToDo("Shopping", 3, Priority.NEUTRAL, 1);

        manager.addToDoMap("School", highPrio);
        manager.addToDoMap("Home", mediumPrio);
        manager.addToDoMap("Home", lowPrio);
        manager.addToDoMap("Home", noPrio);

        List<IToDo> todoList = manager.getToDosByName("Alle");
        List<IToDo> sortedList = manager.sortPriority(todoList);

        assertEquals(highPrio,sortedList.get(0) );
        assertEquals(mediumPrio,sortedList.get(1) );
        assertEquals(lowPrio,sortedList.get(2) );
        assertEquals(noPrio,sortedList.get(3) );
    }

    @Test
    public void testSortDueDate() throws InvalidRepetitionsException {
        IToDo noDueDate = ToDoFactory.createToDo("Study", 3, Priority.HIGH, 1);
        IToDo tomorrow = ToDoFactory.createToDoWithDueDate("Clean", 1, Priority.MEDIUM, LocalDate.now().plusDays(1),1);
        IToDo today = ToDoFactory.createToDoWithDueDate("Workout", 5, Priority.LOW, LocalDate.now(), 4);
        IToDo inTwoDays = ToDoFactory.createToDoWithDueDate("Shopping", 3, Priority.NEUTRAL, LocalDate.now().plusDays(2),1);

        manager.addToDoMap("School", noDueDate);
        manager.addToDoMap("Home", tomorrow);
        manager.addToDoMap("Home", today);
        manager.addToDoMap("Home", inTwoDays);

        List<IToDo> todoList = manager.getToDosByName("Alle");
        List<IToDo> sortedList = manager.sortDueDate(todoList);

        assertEquals(today,sortedList.get(0) );
        assertEquals(tomorrow,sortedList.get(1) );
        assertEquals(inTwoDays,sortedList.get(2) );
        assertEquals(noDueDate,sortedList.get(3) );
    }


    @Test
    void testReset() {
        manager.addToDoMap("Work", simpleTodo);
        manager.reset();

        assertTrue(manager.getAllTodos().isEmpty());
        assertEquals(new ArrayList<>(), manager.getToDosByName("Work"));
    }
}

