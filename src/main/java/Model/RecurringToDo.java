package Model;

import Exceptions.InvalidDueDateException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class RecurringToDo extends SimpleToDo{

    private static final Logger log = LogManager.getLogger(RecurringToDo.class);

    public RecurringToDo(String name, Priority priority, int repetitions, int interval){
        super(name, priority);
        setRepetitions(repetitions);
        this.setInterval(interval);
    }

    public RecurringToDo(String name, Priority priority, LocalDate dueDate, int repetitions, int interval){
        super(name, priority, dueDate);
        setRepetitions(repetitions);
        this.setInterval(interval);
    }

    @Override
    public long getRemainingDays() throws InvalidDueDateException {
        if (getDueDate() == null) {
            log.error("No due date set");
            throw new InvalidDueDateException("No due date set.");
        }
        LocalDate today = LocalDate.now(); // Heutiges Datum

        for(int repetition=0; repetition<getRepetitions(); repetition++){
            LocalDate nextDueDate = getDueDate().plusDays(getInterval()*repetition);
            if(today.isBefore(nextDueDate)|| today.isEqual(nextDueDate)){
                return ChronoUnit.DAYS.between(today, getDueDate().plusDays(getInterval()*repetition));
            }
        }
        log.error("No future due dates available");
        throw new InvalidDueDateException("No future due dates available.");
    }

    @Override
    public String getType(){
        return "RecurringToDo";
    }

}
