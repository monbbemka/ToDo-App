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


public class ToDoFactoryTest {

    private String validName;
    private Priority validPriority;
    private int validRepetitions;
    private int validInterval;
    private LocalDate validDueDate;

    private static final Logger log = LogManager.getLogger(ToDoFactoryTest.class);

    @BeforeEach
    void setUp() {
        log.info("Before each");
        validName = "Hausaufgabe";
        validPriority = Priority.MEDIUM;
        validRepetitions = 3;
        validInterval = 2;
        validDueDate = LocalDate.now().plusDays(5);
    }

    @Test
    public void testCreateToDoValidSimpleToDo() throws InvalidRepetitionsException {
        log.info("testCreateToDoValidSimpleToDo");
        IToDo toDo = ToDoFactory.createToDo(validName, 1, validPriority, validInterval);
        assertEquals("SimpleToDo", toDo.getType());
        assertEquals(validName, toDo.getName());
        assertEquals(1, toDo.getRepetitions());
        assertEquals(validPriority, toDo.getPriority());
        assertEquals(1,toDo.getInterval() ); //bei SimpleTodo soll der Interval immer eins sein
        //Test default Priority
        IToDo toDo1 = ToDoFactory.createToDo(validName, 1, null, validInterval);
        assertEquals(Priority.NEUTRAL, toDo1.getPriority());
    }

    @Test
    void testCreateToDoValidRecurringToDo() throws InvalidRepetitionsException {
        log.info("testCreateToDoValidRecurringToDo");
        IToDo todo = ToDoFactory.createToDo(validName, validRepetitions, validPriority, validInterval);
        assertEquals("RecurringToDo", todo.getType());
        assertEquals(validName, todo.getName());
        assertEquals(validPriority, todo.getPriority());
        assertEquals(validRepetitions, todo.getRepetitions());
        assertEquals(validInterval, todo.getInterval());
        //Test default Priority
        IToDo toDo1 = ToDoFactory.createToDo(validName, validRepetitions, null, validInterval);
        assertEquals(Priority.NEUTRAL, toDo1.getPriority());
    }

    @Test
    public void testCreateToDoWithDueDateRecurringToDo() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testCreateToDoWithDueDateRecurringToDo");
        IToDo toDo = ToDoFactory.createToDoWithDueDate(validName, validRepetitions, validPriority, validDueDate, validInterval);
        assertEquals("RecurringToDo", toDo.getType());
        assertEquals(validName, toDo.getName());
        assertEquals(validRepetitions, toDo.getRepetitions());
        assertEquals(validPriority, toDo.getPriority());
        assertEquals(validDueDate, toDo.getDueDate());
        assertEquals(validInterval,toDo.getInterval() );
        // Test default Priority
        IToDo toDo1 = ToDoFactory.createToDoWithDueDate(validName, validRepetitions, null, validDueDate, validInterval);
        assertEquals(Priority.NEUTRAL, toDo1.getPriority());

    }

    @Test
    void testCreateToDoWithDueDateForSimpleToDo() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testCreateToDoWithDueDateForSimpleToDo");
        IToDo todo = ToDoFactory.createToDoWithDueDate(validName, 1, validPriority, validDueDate, validInterval);
        assertEquals("SimpleToDo", todo.getType());
        assertEquals(validName, todo.getName());
        assertEquals(validPriority, todo.getPriority());
        assertEquals(validDueDate, todo.getDueDate());
        //Test default Priority
        IToDo toDo1 = ToDoFactory.createToDoWithDueDate(validName, 1, null, validDueDate, validInterval);
        assertEquals(Priority.NEUTRAL, toDo1.getPriority());
    }

    @Test
    public void testCreateToDoWithDueDateError() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testCreateToDoWithDueDateError");
        //DueDate in Vergangenheit
        assertThrows(InvalidDueDateException.class, () -> ToDoFactory.createToDoWithDueDate(validName, validRepetitions, validPriority, LocalDate.now().minusDays(3),1));
        //Repetitions kleiner als eins
        assertThrows(InvalidRepetitionsException.class, () -> ToDoFactory.createToDoWithDueDate(validName, -2, validPriority, validDueDate, validInterval ));
        //kein Name
        assertThrows(IllegalArgumentException.class, () -> ToDoFactory.createToDoWithDueDate("", validRepetitions, validPriority, validDueDate, validInterval ));
        //null Name
        assertThrows(IllegalArgumentException.class, () -> ToDoFactory.createToDo(null, validRepetitions, validPriority, validInterval ));
        //Intervall kleiner als 0
        assertThrows(IllegalArgumentException.class, () -> ToDoFactory.createToDoWithDueDate(validName, validRepetitions, validPriority, validDueDate, 0 ));
    }

    @Test
    public void testCreateToDoError() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testCreateToDoError");
        //Repetitions kleiner als eins
        assertThrows(InvalidRepetitionsException.class, () -> ToDoFactory.createToDo(validName, -2, validPriority, validInterval ));
        //kein Name
        assertThrows(IllegalArgumentException.class, () -> ToDoFactory.createToDo("", validRepetitions, validPriority, validInterval ));
        //null Name
        assertThrows(IllegalArgumentException.class, () -> ToDoFactory.createToDo(null, validRepetitions, validPriority, validInterval ));
        //Intervall kleiner als 0
        assertThrows(IllegalArgumentException.class, () -> ToDoFactory.createToDo(validName, validRepetitions, validPriority,  0 ));
    }

    @Test
    void testCreateToDoWithMaxRepetitions() throws InvalidRepetitionsException {
        log.info("testCreateToDoWithMaxRepetitions");
        // Randfall: Sehr hohe Wiederholungszahl
        int maxRepetitions = Integer.MAX_VALUE;
        IToDo todo = ToDoFactory.createToDo(validName, maxRepetitions, validPriority, validInterval);
        assertEquals("RecurringToDo", todo.getType());
        assertEquals(maxRepetitions, todo.getRepetitions());
    }

    @Test
    void testCreateToDoWithMinimalInterval() throws InvalidRepetitionsException {
        log.info("testCreateToDoWithMinimalInterval");
        // Randfall: Minimaler gültiger Intervall
        IToDo todo = ToDoFactory.createToDo(validName, validRepetitions, validPriority, 1);
        assertEquals("RecurringToDo", todo.getType());
        assertEquals(1, todo.getInterval());
    }

    @Test
    void testCreateToDoWithMaxInterval() throws InvalidRepetitionsException {
        log.info("testCreateTodoWithMaxInterval");
        // Randfall: Maximaler gültiger Intervall
        int maxInterval = Integer.MAX_VALUE;
        IToDo todo = ToDoFactory.createToDo(validName, validRepetitions, validPriority, maxInterval);
        assertEquals("RecurringToDo", todo.getType());
        assertEquals(maxInterval, todo.getInterval());
    }

    @Test
    void testCreateToDoWithDueDateToday() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testCreateToDoWithDueDateToday");
        // Randfall: Fälligkeitsdatum ist heute
        LocalDate today = LocalDate.now();
        IToDo todo = ToDoFactory.createToDoWithDueDate(validName, validRepetitions, validPriority, LocalDate.now(),validInterval);
    }

    @Test
    void testCreateToDoWithDueDateFarFuture() throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("testCreateToDoWithDueDateFarFuture");
        // Randfall: Fälligkeitsdatum in weiter Zukunft
        LocalDate farFutureDate = LocalDate.now().plusYears(100);
        IToDo todo = ToDoFactory.createToDoWithDueDate(validName, 1, validPriority, farFutureDate, validInterval);
        assertEquals("SimpleToDo", todo.getType());
        assertEquals(farFutureDate, todo.getDueDate());
    }

    @Test
    void testCreateToDoWithMaxIntervalAndRepetitions() throws InvalidRepetitionsException {
        log.info("testCreateToDoWithMaxIntervalAndRepetitions");
        // Randfall: Kombination aus maximalem Intervall und Wiederholungszahl
        int maxInterval = Integer.MAX_VALUE;
        int maxRepetitions = Integer.MAX_VALUE;
        IToDo todo = ToDoFactory.createToDo(validName, maxRepetitions, validPriority, maxInterval);
        assertEquals("RecurringToDo", todo.getType());
        assertEquals(maxInterval, todo.getInterval());
        assertEquals(maxRepetitions, todo.getRepetitions());
    }

}
