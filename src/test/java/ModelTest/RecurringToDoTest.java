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
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

public class RecurringToDoTest {

    private IToDo recurringToDoWithDueDate;
    private IToDo recurringToDoWithoutDueDate;
    private LocalDate dueDate;

    private static final Logger log = LogManager.getLogger(RecurringToDoTest.class);

    @BeforeEach
    void setUp() throws InvalidRepetitionsException, InvalidDueDateException {
        dueDate = LocalDate.now().plusDays(5); // Fälligkeitsdatum in 5 Tagen
        recurringToDoWithDueDate = ToDoFactory.createToDoWithDueDate("Recurring Task with Due Date", 5, Priority.HIGH, dueDate, 10);
        recurringToDoWithoutDueDate = ToDoFactory.createToDo("Recurring Task without Due Date",3, Priority.MEDIUM, 2);
    }

    @Test
    void testConstructorWithNameAndPriority() throws InvalidRepetitionsException {
        log.info("testConstructorWithNameAndPriority");
        assertEquals("Recurring Task without Due Date", recurringToDoWithoutDueDate.getName());
        assertEquals(Priority.MEDIUM, recurringToDoWithoutDueDate.getPriority());
        assertEquals(3, recurringToDoWithoutDueDate.getRepetitions());
        assertEquals(2, recurringToDoWithoutDueDate.getInterval());
    }

    @Test
    void testConstructorWithNamePriorityAndDueDate() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testConstructorWithNamePriorityAndDueDate");
        assertEquals("Recurring Task with Due Date", recurringToDoWithDueDate.getName());
        assertEquals(Priority.HIGH, recurringToDoWithDueDate.getPriority());
        assertEquals(LocalDate.now().plusDays(5), recurringToDoWithDueDate.getDueDate());
        assertEquals(5, recurringToDoWithDueDate.getRepetitions());
        assertEquals(10, recurringToDoWithDueDate.getInterval());
    }

    @Test
    void testGetRemainingDaysValid() throws InvalidDueDateException, InvalidRepetitionsException {
        log.info("testGetRemainingDaysValid");
        // Die erste Fälligkeit sollte in 5 Tagen sein
        assertEquals(5, recurringToDoWithDueDate.getRemainingDays());
    }

    /*
    ToDo: Nachfragen da immer exception der Factory geworfen wird, nicht von getRemainingDays bzw entfernen wenn die Methode
    durch scheduled Timer wegfällt
     */
    @Disabled
    void testGetRemainingDaysWithAllDatesInPast() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testGetRemainingDaysWithAllDatesInPast");
        LocalDate dueDate = LocalDate.now().minusDays(15);
        IToDo recurringToDo = ToDoFactory.createToDoWithDueDate("Test Task",3, Priority.MEDIUM, dueDate, 5);

        assertThrows(InvalidDueDateException.class, recurringToDo::getRemainingDays);
    }

    @Disabled
    void testGetRemainingDaysThrowsExceptionForNoDueDate() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testGetRemainingDaysThrowsExceptionForNoDueDate");
        IToDo recurringToDo = ToDoFactory.createToDoWithDueDate("Test Task",3, Priority.MEDIUM,null, 7);
        assertThrows(InvalidDueDateException.class, recurringToDo::getRemainingDays);
    }

    @Test
    void testGetType() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testGetType");
        assertEquals("RecurringToDo", recurringToDoWithDueDate.getType());
        assertEquals("RecurringToDo", recurringToDoWithoutDueDate.getType());
    }

    @Test
    void testConstructorWithDefaultPriority() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testConstructorWithDefaultPriority");
        IToDo recurringToDo = ToDoFactory.createToDo("Test Task",3, null, 7);
        IToDo recurringToDoDueDate = ToDoFactory.createToDoWithDueDate("Test Task",3, null, LocalDate.now().plusDays(3), 7);
        assertEquals(Priority.NEUTRAL, recurringToDo.getPriority());
        assertEquals(Priority.NEUTRAL, recurringToDoDueDate.getPriority());
    }

    @Test
    void testConstructorWithMinimalRepetitionsAndInterval() throws InvalidRepetitionsException {
        log.info("testConstructorWithMinimalRepetitionsAndInterval");
        IToDo recurringToDo = ToDoFactory.createToDo("Minimal Task", 1, Priority.HIGH, 1);
        assertEquals(1, recurringToDo.getRepetitions());
        assertEquals(1, recurringToDo.getInterval());
    }

    @Test
    void testConstructorWithZeroRepetitionsThrowsException() {
        log.info("testConstructorWithZeroRepetitionsException");
        assertThrows(InvalidRepetitionsException.class, () -> ToDoFactory.createToDo("Invalid Task",0, Priority.HIGH, 1));
    }

    @Test
    void testConstructorWithNegativeInterval() {
        log.info("testConstructorWithNegativeIntervalException");
       assertThrows(IllegalArgumentException.class, () -> ToDoFactory.createToDo("Invalid Task",3, Priority.HIGH, -3));
    }

}
