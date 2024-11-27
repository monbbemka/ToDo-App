package Model;

import Exceptions.MissingDueDateException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.Date;

public interface IToDo {

    String getName();

    int getRepetitions();

    boolean isCompleted();

    void complete();

    void setName(String name);

    Priority getPriority();

    void setPriority(Priority priority);

    LocalDate getDueDate() throws MissingDueDateException;

    void setDueDate(LocalDate dueDate);

    void setRepetitions(int repetitions);

    void setInterval(int interval);

    int getInterval();

    String toString();

    boolean equals(IToDo toDo);

    int hashCode();

    void uncomplete();

    long getRemainingDays() throws MissingDueDateException;
}
