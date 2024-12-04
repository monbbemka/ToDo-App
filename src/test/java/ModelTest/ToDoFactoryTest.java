package ModelTest;

import static org.junit.jupiter.api.Assertions.*;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Model.IToDo;
import Model.Priority;
//import Model.SimpleToDo;
import Model.ToDoFactory;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;


public class ToDoFactoryTest {

    @Test
    public void testCreateToDo() throws InvalidRepetitionsException {
        IToDo toDo = ToDoFactory.createToDo("Hausaufgaben", 1, Priority.NEUTRAL, 1);
        assertEquals("SimpleToDo", toDo.getType());
        assertEquals("Hausaufgaben", toDo.getName());
        assertEquals(1, toDo.getRepetitions());
        assertEquals(Priority.NEUTRAL, toDo.getPriority());
        assertEquals(1,toDo.getInterval() );
        // Priority default Test
        IToDo toDo1 = ToDoFactory.createToDo("Müll rausbringen", 10, null,  7);
        assertEquals(Priority.NEUTRAL, toDo1.getPriority());
    }

    @Test
    public void testCreateToDoWithDueDate() throws InvalidRepetitionsException, InvalidDueDateException {
        IToDo toDo = ToDoFactory.createToDoWithDueDate("Müll rausbringen", 10, Priority.HIGH, LocalDate.now(), 7);
        assertEquals("RecurringToDo", toDo.getType());
        assertEquals("Müll rausbringen", toDo.getName());
        assertEquals(10, toDo.getRepetitions());
        assertEquals(Priority.HIGH, toDo.getPriority());
        assertEquals(LocalDate.now(), toDo.getDueDate());
        assertEquals(7,toDo.getInterval() );
        // Priority default Test
        IToDo toDo1 = ToDoFactory.createToDoWithDueDate("Müll rausbringen", 10, null, LocalDate.now(), 7);
        assertEquals(Priority.NEUTRAL, toDo1.getPriority());

    }

    @Test
    public void testCreateToDoWithDueDateError() throws InvalidRepetitionsException, InvalidDueDateException {
        assertThrows(InvalidDueDateException.class, () -> ToDoFactory.createToDoWithDueDate("Spülmaschine ausräumen", 3, Priority.NEUTRAL, LocalDate.now().minusDays(3),1));
        assertThrows(InvalidRepetitionsException.class, () -> ToDoFactory.createToDoWithDueDate("Kochen", -2, Priority.LOW, LocalDate.now().plusDays(5), 2 ));
        assertThrows(IllegalArgumentException.class, () -> ToDoFactory.createToDoWithDueDate("", 3, Priority.LOW, LocalDate.now().plusDays(1), 2 ));
        assertThrows(IllegalArgumentException.class, () -> ToDoFactory.createToDoWithDueDate("Klo putzen", 3, Priority.LOW, LocalDate.now().plusDays(1), 0 ));
    }

}
