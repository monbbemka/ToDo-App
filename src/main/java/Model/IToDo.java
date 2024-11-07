package Model;

public interface IToDo {

    String getName();

    int getRepetitions();

    boolean isCompleted();

    void complete();

    void setName(String name);

    Priority getPriority();

    void setPriority(Priority priority);

}
