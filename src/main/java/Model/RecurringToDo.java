package Model;

import java.util.Date;

class RecurringToDo extends SimpleToDo{
    private int repetitions;

    public RecurringToDo(String name, Priority priority, int repetitions){
        super(name, priority);
        this.repetitions=repetitions;
    }

    public RecurringToDo(String name, Priority priority, Date dueDate, int repetitions){
        super(name, priority, dueDate);
        this.repetitions=repetitions;
    }

    @Override
    public void setRepetitions(int repetitions){
        if(repetitions > 1){
            this.repetitions = repetitions;
        } else {
            if(getDueDate()==null){
                ToDoFactory.createToDo(getName(),repetitions,getPriority());
            } else {
                ToDoFactory.createToDoWithDueDate(getName(),repetitions,getPriority(),getDueDate());
            }
        }
    }
}
