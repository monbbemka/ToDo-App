package Model;

import Exceptions.InvalidDueDateException;

import java.time.LocalDate;

/**
 * Dieses Interface enthält die Grundstruktur unserer ToDos, SimpleToDo und RecurringToDo erben von diesem.
 */
public interface IToDo {

    String getName();

    int getRepetitions();

    boolean isCompleted();

    void complete();

    void setName(String name);

    Priority getPriority();

    void setPriority(Priority priority);

    LocalDate getDueDate();

    void setDueDate(LocalDate dueDate) throws InvalidDueDateException;

    void setRepetitions(int repetitions);

    void setInterval(int interval);

    int getInterval();

    String toString();

    boolean equals(IToDo toDo);

    int hashCode();

    void uncomplete();

    long getRemainingDays() throws InvalidDueDateException;

    String getType();

    LocalDate getCreationDate();

    int getRepeatedTimes();

    void setRepeatedTimes(int repeatedTimes);
}
