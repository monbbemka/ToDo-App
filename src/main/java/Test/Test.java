package Test;

import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;

import java.time.LocalDate;

public class Test {
    public static void main(String[] args) {
        IToDo hausaufgabe = ToDoFactory.createToDoWithDueDate("Hausaufgabe", 1, Priority.HIGH, LocalDate.of(2024,11,20), 2);
        System.out.println(hausaufgabe.getRemainingDays());
        System.out.println(hausaufgabe.getDueDate());

        IToDo besprechung = ToDoFactory.createToDoWithDueDate("Besprechung", 3, Priority.LOW, LocalDate.of(2024,11,21), 3);
        System.out.println(besprechung.getInterval());
        System.out.println(besprechung.getRepetitions());
        System.out.println(besprechung.getRemainingDays());
    }
}
