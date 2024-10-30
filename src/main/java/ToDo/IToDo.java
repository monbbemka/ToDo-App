package ToDo;

public interface IToDo {

    String getName();
    int getRepetitions();
    boolean isCompleted();
    void markAsCompleted();
    void editName(String name);
    void editRepetitions(int repetitions);
    void getPriority();
    void editPriority(Priority priority);
    void delete();

}
