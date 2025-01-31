package ModelTest;

import static org.junit.jupiter.api.Assertions.*;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

public class SimpleToDoTest {

    private IToDo simpleToDo;
    private IToDo simpleToDoWithDueDate;

    private static final Logger log = LogManager.getLogger(SimpleToDoTest.class);

    @BeforeEach
    void setUp() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("Before each");
        simpleToDo = ToDoFactory.createToDo("Test Task", 1, Priority.HIGH, 1 );
        simpleToDoWithDueDate = ToDoFactory.createToDoWithDueDate("Task with Due Date", 1, Priority.MEDIUM, LocalDate.now().plusDays(5), 1);
    }

    @Test
    void testConstructorWithoutDueDate() {
        log.info("testConstructorWithoutDueDate");
        assertEquals("Test Task", simpleToDo.getName());
        assertEquals(Priority.HIGH, simpleToDo.getPriority());
        assertFalse(simpleToDo.isCompleted());
        assertEquals(1, simpleToDo.getRepetitions());
        assertEquals(1, simpleToDo.getInterval());
        assertNull(simpleToDo.getDueDate());
    }

    @Test
    void testConstructorWithDueDate() {
        log.info("testConstructorWithDueDate");
        assertEquals("Task with Due Date", simpleToDoWithDueDate.getName());
        assertEquals(Priority.MEDIUM, simpleToDoWithDueDate.getPriority());
        assertEquals(LocalDate.now().plusDays(5), simpleToDoWithDueDate.getDueDate());
    }

    @Test
    void testComplete() {
        log.info("testComplete");
        simpleToDo.complete();
        assertTrue(simpleToDo.isCompleted());
    }

    @Test
    void testUncomplete() {
        log.info("testUncomplete");
        simpleToDo.complete();
        simpleToDo.uncomplete();
        assertFalse(simpleToDo.isCompleted());
    }

    @Test
    void testSetName() {
        log.info("testSetName");
        simpleToDo.setName("New Task Name");
        assertEquals("New Task Name", simpleToDo.getName());
    }

    @Test
    void testSetPriority() {
        log.info("testSetPriority");
        simpleToDo.setPriority(Priority.LOW);
        assertEquals(Priority.LOW, simpleToDo.getPriority());
    }

    @Test
    void testSetDueDateValid() throws InvalidDueDateException {
        log.info("testSetDueDateValid");
        LocalDate newDueDate = LocalDate.now().plusDays(10);
        simpleToDo.setDueDate(newDueDate);
        assertEquals(newDueDate, simpleToDo.getDueDate());
    }

    @Test
    void testSetDueDateInvalid() {
        log.info("testSetDueDateInvalid");
        LocalDate pastDate = LocalDate.now().minusDays(5);
        assertThrows(InvalidDueDateException.class, () -> simpleToDo.setDueDate(pastDate));
    }

    /*
    Änderung nur zu Testzwecken, in der Anwendung sollten alle Änderungen über ToDoList.updateToDoRepetitions()
    erfolgen, da ein SimpleToDo sich nicht wiederholen kann und damit auch keinen Intervall > 1 hat.
     */
    @Test
    void testSetIntervalWithRepetitionsAndValidInterval() {
        log.info("testSetIntervalWithRepetitions");
        simpleToDo.setRepetitions(2);
        simpleToDo.setInterval(3);
        assertEquals(3, simpleToDo.getInterval());

    }

    /*
    Änderung nur zu Testzwecken, in der Anwendung sollten alle Änderungen über ToDoList.updateToDoRepetitions()
    erfolgen, da ein SimpleToDo sich nicht wiederholen kann und damit auch keinen Intervall > 1 hat.
     */
    @Test
    void testSetIntervalWithRepetitionsAndInvalidInterval() {
        log.info("testSetIntervalWithRepetitions");
        simpleToDo.setRepetitions(2);
        assertThrows(IllegalArgumentException.class, () -> {
            simpleToDo.setInterval(0);
        });

    }

    /*
    Änderung nur zu Testzwecken, in der Anwendung sollten alle Änderungen über ToDoList.updateToDoRepetitions()
    erfolgen, da ein SimpleToDo sich nicht wiederholen kann und damit auch keinen Intervall > 1 hat.
     */
    @Test
    void testSetIntervalWithMinimalValidValue() {
        log.info("testSetIntervalWithMinimalValidValue");
        simpleToDo.setRepetitions(2);
        simpleToDo.setInterval(1); // Minimal gültiger Wert
        assertEquals(1, simpleToDo.getInterval());
    }

    @Test
    void testSetIntervalIgnoredForInvalidValueWithoutRepetitions() {
        log.info("testSetIntervalWithMinimalValidValue");
        simpleToDo.setRepetitions(1); // repetitions = 1
        simpleToDo.setInterval(0); // Invalid interval, aber ignoriert
        assertEquals(1, simpleToDo.getInterval());
    }


    @Test
    void testSetIntervalWithoutRepetitions() {
        log.info("testSetIntervalWithoutRepetitions");
        simpleToDo.setInterval(3);
        assertEquals(1, simpleToDo.getInterval());
    }

    /*
    Änderung nur zu Testzwecken, in der Anwendung sollten alle Änderungen über die ToDoList.updateToDoRepetitions
    erfolgen, da ein SimpleToDo sich nicht wiederholen kann und damit auch keinen Intervall > 1 hat.
     */
    @Test
    void testSetRepetitions() {
        log.info("testSetRepetitions");
        simpleToDo.setRepetitions(5);
        assertEquals(5, simpleToDo.getRepetitions());
    }

    @Test
    void testGetRemainingDays() throws InvalidDueDateException, InvalidRepetitionsException {
        log.info("testGetRemainingDays");
        assertEquals(5, simpleToDoWithDueDate.getRemainingDays());
        //Test von Randfall: dueDate heute
        IToDo simpleToDoToday = ToDoFactory.createToDoWithDueDate("Task with Due Date", 1, Priority.MEDIUM, LocalDate.now(),1);
        assertEquals(0, simpleToDoToday.getRemainingDays());
    }

    @Test
    void testGetRemainingDaysNoDueDate() {
        log.info("testGetRemainingDaysNoDueDate");
        assertThrows(InvalidDueDateException.class, () -> simpleToDo.getRemainingDays());
    }

    @Test
    void testEqualsAndHashCode() throws InvalidRepetitionsException {
        log.info("testEqualsAndHashCode");
        IToDo sameToDo = ToDoFactory.createToDo("Test Task", 1, Priority.HIGH, 1 );
        assertTrue(simpleToDo.equals(sameToDo));
        assertEquals(simpleToDo.hashCode(), sameToDo.hashCode());
    }

    @Test
    void testToString() {
        log.info("testToString");
        String expected = "SimpleToDo {name='Test Task', dueDate=null, completed=false, priority=HIGH, interval=1, repetitions=1, repeatedTimes=1, creationDate=" + LocalDate.now() + "}";
        assertEquals(expected, simpleToDo.toString());
    }

    @Test
    void testGetType() {
        log.info("testGetType");
        assertEquals("SimpleToDo", simpleToDo.getType());
    }

    @Test
    void testDefaultPriorityWhenNullProvided() throws InvalidRepetitionsException {
        log.info("testDefaultPriorityWhenNullProvided");
        IToDo toDoWithDefaultPriority = ToDoFactory.createToDo("Task with Default Priority", 1, null, 1);
        assertEquals(Priority.NEUTRAL, toDoWithDefaultPriority.getPriority());
    }

    @Test
    void testGetCreationDate(){
        log.info("testGetCreationDate");
        assertEquals(LocalDate.now(), simpleToDo.getCreationDate());
    }

    @Test
    void testGetRepeatedTimes(){
        log.info("testGetRepeatedTimes");
        assertEquals(1, simpleToDo.getRepeatedTimes());
    }

    @Test
    void testSetRepeatedTimes() {
        log.info("testSetRepeatedTimes");
        simpleToDo.setRepeatedTimes(2);
        assertEquals(1, simpleToDo.getRepeatedTimes()); //Wert sollte eins bleiben bei SimpleToDo
    }
}

