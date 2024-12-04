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
    }

    @Test
    public void testCreateToDoWithDueDate() throws InvalidRepetitionsException, InvalidDueDateException {
        IToDo toDo = ToDoFactory.createToDoWithDueDate("Müll rausbringen", 10, Priority.HIGH, LocalDate.now(), 7);
        assertEquals("SimpleToDo", toDo.getType());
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
    public void testCreateToDoWithPriority() throws InvalidRepetitionsException, InvalidDueDateException {}

}
