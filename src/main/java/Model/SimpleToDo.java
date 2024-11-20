package Model;

import Management.ToDoList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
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
        this.priority=priority;
        completed=false;
        this.repetitions=1;
    }

    public SimpleToDo(String name, Priority priority, LocalDate dueDate){
        this.name = name;
        this.priority=priority;
        completed=false;
        this.repetitions=1;
        this.dueDate=dueDate;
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
    }

    @Override
    public void setName(String name){
        this.name = name;
    }

    @Override
    public Priority getPriority(){
        return priority;
    }

    @Override
    public void setPriority(Priority priority){
        this.priority=priority;
    }

    @Override
    public LocalDate getDueDate(){
        if(dueDate!=null){
            return dueDate;
        } else {
            return null; //Muss man noch ändern
        }
    }

    @Override
    public void setDueDate(LocalDate dueDate){
        this.dueDate=dueDate;
    }

    @Override
    public void setInterval(int interval){
        if(repetitions>1) {
            this.interval = interval;
        } else {
            this.interval=0;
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
    }

    @Override
    public long getRemainingDays(){
        if (getDueDate() == null) {
            throw new IllegalStateException("No due date set.");
        }
        LocalDate today = LocalDate.now(); // Heutiges Datum
        return ChronoUnit.DAYS.between(today, getDueDate());
    }
}
