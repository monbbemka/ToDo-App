package Model;

import Exceptions.InvalidDueDateException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

class SimpleToDo implements IToDo{
    private String name;
    private LocalDate dueDate;
    private boolean completed;
    private Priority priority;
    private int interval;
    private int repetitions;

    private static final Logger log = LogManager.getLogger(SimpleToDo.class);

    public SimpleToDo(String name, Priority priority){
        this.name = name;
        if(priority!=null){
            this.priority = priority;
        } else {
            this.priority = Priority.NEUTRAL;
        }
        completed=false;
        this.repetitions=1;
        this.interval=1;
    }

    public SimpleToDo(String name, Priority priority, LocalDate dueDate){
        this.name = name;
        if(priority!=null){
            this.priority = priority;
        } else {
            this.priority = Priority.NEUTRAL;
        }
        completed=false;
        this.repetitions=1;
        this.dueDate=dueDate;
        this.interval=1;
    }

    @Override
    public String getName(){
        return name;
    }

    @Override
    public int getRepetitions(){
        return repetitions;
    }

    @Override
    public boolean isCompleted(){
        return completed;
    }

    @Override
    public void complete(){
        completed=true;
        log.info("Completing todo: " + this.getName() + "completed is" + completed);
    }

    @Override
    public void setName(String name){
        this.name = name;
        log.info("Updating todo name to " + name);
    }

    @Override
    public Priority getPriority(){
        return priority;
    }

    @Override
    public void setPriority(Priority priority){
        this.priority=priority;
        log.info("Updating todo priority to " + priority);
    }

    @Override
    public LocalDate getDueDate(){
        if(dueDate!=null){
            return dueDate;
        }
        log.warn("No Due Date set");
        return null;
    }

    @Override
    public void setDueDate(LocalDate dueDate) throws InvalidDueDateException{
        this.dueDate=dueDate;
        log.info("Updating todo due date to " + dueDate);
        if(dueDate== null|| dueDate.isBefore(LocalDate.now())){
            log.error("Due Date: " + dueDate + " is invalid.");
            throw new InvalidDueDateException("Due Date: " + dueDate + " is invalid.");
        }
    }

    @Override
    public void setInterval(int interval){
        if(repetitions>1) {
            this.interval = interval;
            log.info("Updating todo interval to " + interval);
            if(interval<1){
                log.error("Interval must be greater than 0.");
                throw new IllegalArgumentException("Interval must be greater than 0.");
            }
        } else {
            log.warn("No interval possible, because there are no repetitions");
            this.interval=1;
        }
    }

    @Override
    public int getInterval(){
        if(interval>=1) {
            return interval;
        }
        return 0;
    }

    @Override
    public void setRepetitions(int repetitions){   //return type IToDo? Zur Weiterverarbeitung
        this.repetitions = repetitions;
        log.info("Updating todo repetitions to " + repetitions);
        if(this instanceof SimpleToDo && repetitions != 1){
            log.info("SimpleToDo is not repeatable, if ToDoList.updateToDoRepetitions() is used, the ToDo will be replaced.");
        }
        if(this instanceof RecurringToDo && repetitions == 1){
            log.info("RecurringToDo has to repeat, if ToDoList.updateToDoRepetitions() is used, the ToDo will be replaced.");
        }
    }

    @Override
    public String toString() {
        return "SimpleToDo{" +
                "name='" + name + '\'' +
                ", dueDate=" + dueDate +
                ", completed=" + completed +
                ", priority=" + priority +
                ", interval=" + interval +
                ", repetitions=" + repetitions +
                '}';
    }

    @Override
    public boolean equals(IToDo toDo) {
        if (this == toDo) return true;
        if (toDo == null || getClass() != toDo.getClass()) return false;
        SimpleToDo that = (SimpleToDo) toDo;
        return completed == that.completed && interval == that.interval && repetitions == that.repetitions && Objects.equals(name, that.name) && Objects.equals(dueDate, that.dueDate) && priority == that.priority;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, dueDate, completed, priority, interval, repetitions);
    }

    @Override
    public void uncomplete(){
        completed=false;
        log.info("Uncompleting todo: " + this.getName() + "completed is" + completed);
    }

    @Override
    public long getRemainingDays() throws InvalidDueDateException {
        if (getDueDate() == null) {
            log.error("No due date set");
            throw new InvalidDueDateException("No due date set.");
        }
        LocalDate today = LocalDate.now(); // Heutiges Datum
        return ChronoUnit.DAYS.between(today, getDueDate());
    }

    @Override
    public String getType(){
        return "SimpleToDo";
    }
}
