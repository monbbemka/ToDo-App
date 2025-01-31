package Model;

import Exceptions.InvalidDueDateException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * Diese Klasse enthält alle Methoden und Attribute eines SimpleToDos.
 * Ein SimpleToDo ist ein ToDo, das nicht wiederholt wird, d.h. es findet nur einmal statt.
 * Die repetitions sind daher immer 1 und der Intervall ebenso.
 */
class SimpleToDo implements IToDo{
    private String name;
    private LocalDate dueDate;
    private boolean completed;
    private Priority priority;
    private int interval;
    private int repetitions;
    private LocalDate creationDate;
    private int repeatedTimes;

    private static final Logger log = LogManager.getLogger(SimpleToDo.class);

    /**
     * Konstruktor von SimpleToDo ohne DueDate. Repetitions, repeatedTimes und interval werden auf 1 gesetzt.
     * CreationDate wird auf das heutige Datum gesetzt.
     * @param name Name des ToDos
     * @param priority Priorität des ToDos
     */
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
        this.creationDate=LocalDate.now();
        repeatedTimes=1;
    }

    /**
     * Konstruktor von SimpleToDo mit DueDate. Repetitions, repeatedTimes und interval werden auf 1 gesetzt.
     * CreationDate wird auf das heutige Datum gesetzt.
     * @param name Name des ToDos
     * @param priority Priorität des ToDos
     * @param dueDate Fälligkeitsdatum des ToDos
     */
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
        this.repeatedTimes=1;
        this.creationDate=LocalDate.now();
    }

    /**
     * Gibt den Namen des ToDos zurück.
     * @return name
     */
    @Override
    public String getName(){
        return name;
    }

    /**
     * Gibt die Wiederholungsanzahl des ToDos zurück.
     * @return repetitions
     */
    @Override
    public int getRepetitions(){
        return repetitions;
    }

    /**
     * Gibt zurück, ob ein ToDo schon erledigt wurde oder nicht.
     * @return completed, Wahr, wenn es schon erledigt wurde, falsch, wenn nicht
     */
    @Override
    public boolean isCompleted(){
        return completed;
    }

    /**
     * Gibt das Datum zurück, an dem das ToDo erstellt wurde.
     * @return creationDate, das Erstellungsdatum
     */
    @Override
    public LocalDate getCreationDate(){
        return creationDate;
    }

    /**
     * Gibt zurück, wie oft ein ToDo schon wiederholt wurde.
     * @return repeatedTimes, die Anzahl an Wiederholungen.
     */
    @Override
    public int getRepeatedTimes(){
        return repeatedTimes;
    }


    /**
     * Setzt die wie oft ein ToDo schon wiederholt wurde, wenn es ein SimpleToDo ist
     * kann repeatedTimes nichts anderes als 1 sein.
     * @param repeatedTimes Wie oft das ToDo schon wiederholt wurde.
     */
    @Override
    public void setRepeatedTimes(int repeatedTimes){
        if(repetitions == 1) {
            log.warn("RepeatedTimes stays 1, because SimpleToDo cannot be repeated.");
            this.repeatedTimes = 1;
        } else {
            log.info("Update repeated times to " + repeatedTimes);
            this.repeatedTimes = repeatedTimes;
        }
    }

    /**
     * Setzt den Status eines ToDos auf erledigt.
     */
    @Override
    public void complete(){
        completed=true;
        log.info("Completing todo: " + this.getName() + " completed is " + completed);
    }

    /**
     * Legt den Namen des ToDos fest.
     * @param name Neuer Name des ToDos.
     */
    @Override
    public void setName(String name){
        this.name = name;
        log.info("Updating todo name to " + name);
    }

    /**
     * Gibt die Priorität des ToDos zurück.
     * @return priority
     */
    @Override
    public Priority getPriority(){
        return priority;
    }

    /**
     * Legt die Priorität des ToDos fest.
     * @param priority Neue Priorität des ToDos.
     */
    @Override
    public void setPriority(Priority priority){
        this.priority=priority;
        log.info("Updating todo priority to " + priority);
    }

    /**
     * Gibt das Fälligkeitsdatum des ToDos zurück, wenn es eins gibt.
     * @return DueDate
     */
    @Override
    public LocalDate getDueDate(){
        if(dueDate!=null){
            return dueDate;
        }
        log.warn("No Due Date set");
        return null;
    }

    /**
     * Legt ein neues DueDate für ein ToDo fest.
     * Das DueDate darf nicht in der Vergangenheit liegen.
     * @param dueDate Fälligkeitsdatum
     * @throws InvalidDueDateException Wird geworfen, wenn das DueDate in der Vergangenheit liegt.
     */
    @Override
    public void setDueDate(LocalDate dueDate) throws InvalidDueDateException{
        this.dueDate=dueDate;
        log.info("Updating todo due date to " + dueDate);
        if(dueDate== null|| dueDate.isBefore(LocalDate.now())){
            log.error("Due Date: " + dueDate + " is invalid.");
            throw new InvalidDueDateException("Due Date: " + dueDate + " is invalid.");
        }
    }

    /**
     * Legt das Intervall eines ToDos fest.
     * Das Intervall muss größer als 1 sein.
     * Wenn es sich um ein SimpleToDo handelt, wird das Intervall nicht verändert.
     * @param interval Neues Intervall.
     * @throws IllegalArgumentException Wird geworfen, wenn interval < 1
     */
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

    /**
     * Gibt das Intervall eines ToDos zurück.
     * @return interval
     */
    @Override
    public int getInterval(){
            return interval;
    }

    /**
     * Legt die Wiederholungsanzahl eines ToDos fest.
     * Wird nur durch die updateRepetitions-Methode in ToDoListManager aufgerufen, damit die Logik von SimpleToDos
     * und RecurringToDos nicht verletzt wird und SimpleToDos zu RecurringToDos werden, wenn die Wiederholungen
     * größer als 1 sind und andersherum. Die Methode sollte nicht außerhalb von der oben erwähnten Methode
     * genutzt werden.
     *
     * @param repetitions Neue Wiederholungsanzahl.
     */
    @Override
    public void setRepetitions(int repetitions){
        this.repetitions = repetitions;
        log.info("Updating todo repetitions to " + repetitions);
        if(this instanceof SimpleToDo && repetitions != 1){
            log.info("SimpleToDo is not repeatable, if ToDoList.updateToDoRepetitions() is used, the ToDo will be replaced.");
        }
        if(this instanceof RecurringToDo && repetitions == 1){
            log.info("RecurringToDo has to repeat, if ToDoList.updateToDoRepetitions() is used, the ToDo will be replaced.");
        }
    }

    /**
     * Ermöglicht das Ausdrucken eines ToDos als String.
     * @return alle Werte des ToDos als String.
     */
    @Override
    public String toString() {
        return getType() + " {" +
                "name='" + name + '\'' +
                ", dueDate=" + dueDate +
                ", completed=" + completed +
                ", priority=" + priority +
                ", interval=" + interval +
                ", repetitions=" + repetitions +
                ", repeatedTimes=" + repeatedTimes +
                ", creationDate=" + creationDate +
                '}';
    }

    /**
     * Überprüft, ob zwei ToDos gleich sind.
     * Zwei ToDos sind gleich, wenn sie dieselbe Klasse haben und alle Attribute der beiden ToDos
     * dieselben Werte haben.
     * @param toDo ToDo das mit dem anderen verglichen werden soll.
     * @return true, wenn sie gleich sind und false, wenn nicht.
     */
    @Override
    public boolean equals(IToDo toDo) {
        if (this == toDo) return true;
        if (toDo == null || getClass() != toDo.getClass()) return false;
        SimpleToDo that = (SimpleToDo) toDo;
        return completed == that.completed && interval == that.interval && repetitions == that.repetitions &&
                Objects.equals(name, that.name) && Objects.equals(dueDate, that.dueDate) &&
                priority == that.priority && Objects.equals(creationDate, that.creationDate) && repeatedTimes == that.repeatedTimes;
    }

    /**
     * Gibt den HashCode eines ToDo-Objektes zurück, abhängig von dessen Attributwerten.
     * @return den HashCode.
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, dueDate, completed, priority, interval, repetitions, creationDate, repeatedTimes);
    }

    /**
     * Setzt den Status eines ToDos auf unerledigt, also completed ist false.
     */
    @Override
    public void uncomplete(){
        completed=false;
        log.info("Uncompleting todo: " + this.getName() + " completed is " + completed);
    }

    /**
     * Gibt zurück, wie viele Tage übrig sind, bis das Fälligkeitsdatum erreicht wird.
     * @return die übrige Anzahl an Tagen (positiv, wenn das Fälligkeitsdatum noch nicht erreicht wurde, und
     * negativ, wenn es schon überschritten wurde)
     * @throws InvalidDueDateException Wird geworfen, wenn es kein Fälligkeitsdatum gibt.
     */
    @Override
    public long getRemainingDays() throws InvalidDueDateException {
        if (getDueDate() == null) {
            log.error("No Due Date set");
            throw new InvalidDueDateException("No due date set.");
        }
        LocalDate today = LocalDate.now(); // Heutiges Datum
        return ChronoUnit.DAYS.between(today, getDueDate());
    }

    /**
     * Gibt den Typ bzw. die Klasse eines ToDos als String zurück.
     * @return "SimpleToDo" bei allen Objekten aus SimpleToDo.
     */
    @Override
    public String getType(){
        return "SimpleToDo";
    }
}
