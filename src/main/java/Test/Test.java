package Test;

import Exceptions.InvalidRepetitionsException;
import Exceptions.InvalidDueDateException;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;

import java.time.LocalDate;

public class Test {
    public static void main(String[] args) throws InvalidRepetitionsException, InvalidDueDateException {
        IToDo hausaufgabe = ToDoFactory.createToDo("Hausaufgabe", 5, null, 2);
        System.out.println(hausaufgabe.getType());

//        IToDo besprechung = ToDoFactory.createToDoWithDueDate("Besprechung", 3, Priority.LOW, LocalDate.of(2024,11,29), 3);
//        System.out.println(besprechung.getInterval());
//        System.out.println(besprechung.getRepetitions());
//        System.out.println(besprechung.getRemainingDays());
    }
}
