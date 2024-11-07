package Model;

import java.util.Date;

public interface IToDo {

    String getName();

    int getRepetitions();

    boolean isCompleted();

    void complete();

    void setName(String name);

    Priority getPriority();

    void setPriority(Priority priority);

    Date getDueDate();

    void setDueDate(Date dueDate);

    void setRepetitions(int repetitions);

    void setIntervall(int intervall);

    void getIntervall();

    String toString();

    boolean equals(IToDo toDo);

    int hashCode();
}
