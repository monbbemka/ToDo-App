package Management;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;


/**
In dieser Klasse befinden sich Verwaltungsmethoden für alle verschieden ToDos,
wie, z.B. löschen, hinzufügen oder bearbeiten. Außerdem werden hier verschiedene Listen auf einer Map erstellt,
auf denen sich die ToDos befinden. Es gibt immer nur eine Instanz des ToDoListManagers (Singleton).
 */

public class ToDoListManager extends RuntimeException {

    private List<IToDo> allToDos;
    private static ToDoListManager instance;
    private Map<String, List<IToDo>> mapToDos;
    private ScheduledExecutorService recurringToDoGenerator;


    private static final Logger log = LogManager.getLogger(ToDoListManager.class);


    /**
     * Konstruktor des ToDoListManagers. Initialisiert die Map und fügt einen Key für die Liste aller ToDos in diese ein.
     * Er startet außerdem die Methode uncheckRecurringToDos(), damit dort ein Thread gestartet wird.
     */
    private ToDoListManager() {
        this.mapToDos = new HashMap<>();
        this.allToDos = new ArrayList<>();
        mapToDos.put("Alle", allToDos);
        uncheckRecurringToDos();
    }

    /**
     * Gibt eine Kopie der derzeitigen Map zurück.
     *
     * @return
     */
    public Map<String, List<IToDo>> getMap() {
        return new HashMap<>(mapToDos);
    }

    /**
     * Fügt einen neuen Key zur Map hinzu, d.h. eine neue Kategorie in der ToDos gespeichert werden können.
     *
     * @param category der neue Key
     */
    public void addKey(String category) {
        log.info("New key: " + category);
        mapToDos.put(category, new ArrayList<>());
    }

    /**
     * Startet einen Thread der jeden Tag die Liste aller RecurringToDos durchgeht, dann die mit dem heutigen Datum als Fälligkeitsdatum bzw. die, die
     * laut ihrem Intervall nun dran sind, findet und sie auf uncompleted setzt.
     * Wenn das gemacht wurde, wird die Wiederholungszahl um eins verringert,
     * die Anzahl der bisherigen Wiederholungen um 1 erhöht und
     * das nächste dueDate gesetzt.
     */
    private void uncheckRecurringToDos() {
        recurringToDoGenerator = Executors.newScheduledThreadPool(1);
        recurringToDoGenerator.scheduleAtFixedRate(() -> {
            log.info("Going through recurring ToDos");
            getRecurringToDos().parallelStream()
                    .filter(recurringToDo -> {
                        //ToDo hat DueDate
                        if(recurringToDo.getDueDate()!=null){
                            // wenn es abgehakt und heute fällig ist, wird es weiterverarbeitet
                            return recurringToDo.isCompleted()&&recurringToDo.getRemainingDays()==0;
                        } else {
                            // oder wenn der nächste vom CreationDate entfernte Intervall heute ist und das ToDo abgehakt ist
                            return recurringToDo.isCompleted()&&recurringToDo.getCreationDate().plusDays(recurringToDo.getInterval()*recurringToDo.getRepeatedTimes()).isEqual(LocalDate.now());
                        }
                    })
                    .forEach(recurringToDo -> {
                        // ToDo ist nicht mehr angehakt
                        recurringToDo.uncomplete();
                        //wenn das ToDo ein DueDate hat wird es erneuert
                        if (recurringToDo.getDueDate() != null) {
                            recurringToDo.setDueDate(recurringToDo.getDueDate().plusDays(recurringToDo.getInterval()));
                        }
                        //Die Anzahl der bisherigen Wiederholungen wird um eins erhöht
                        recurringToDo.setRepeatedTimes(recurringToDo.getRepeatedTimes()+1);

                        //Die Wiederholungszahl wird um eins verringert, damit ToDos nur so oft wiederholt werden wie gewünscht
                        try {
                            updateToDoRepetitions(recurringToDo, recurringToDo.getRepetitions() - 1);
                        } catch (InvalidRepetitionsException e) {
                            log.error(e.getMessage());
                            throw new RuntimeException(e);
                        }
                    });
        }, 0, 1, TimeUnit.HOURS);
    }


    /**
     * Diese Methode fügt ein ToDo auf die gewünschte Liste innerhalb einer Map hinzu.
     * Wenn die Liste noch nicht existiert, wird sie erstellt und der Map hinzugefügt.
     * Wenn eine beliebige Liste ausgewählt wird, wird dass ToDo zusätzlich noch auf
     * die Liste aller ToDos hinzugefügt.
     * @param category
     * @param toDo
     */
    public void addToDoMap(String category, IToDo toDo) {
        List<IToDo> toDoList = mapToDos.get(category);
       /*
        Wenn keine ToDo-Liste mit dem gewünschten Namen existiert wird eine erstellt und
        der Map hinzugefügt
       */
        if (toDoList == null) {
            toDoList = new ArrayList<>();
            mapToDos.put(category, toDoList);
            log.info("ToDoList " + category + " added to the map");
        }

        toDoList.add(toDo); // Wird der gewünschten Kategorie hinzugefügt
        log.info("ToDo added to " + category);
        if (!category.equals("Alle")) {
            allToDos.add(toDo);// Wird der Liste aller ToDos hinzugefügt
            log.info("ToDo added to list of all ToDos");
        }


    }

    /**
     * Gibt die ToDo-Liste mit dem gesuchten Key zurück.
     *
     * @param category gesuchter Key
     * @return zugehörige ToDo-Liste
     * @throws NullPointerException wenn der Key nicht in der Map existiert
     */
    public List<IToDo> getToDosByName(String category) {
        if (mapToDos.containsKey(category)) {
            return new ArrayList<IToDo>(mapToDos.get(category));
        } else {
            log.warn("Key " + category + " does not exist");
            return new ArrayList<>();
        }

    }

    /**
     * Gibt die aktuelle ToDoListManager-Instanz zurück, damit immer nur eine existiert.
     * Wenn noch keine existiert, wird eine erstellt.
     * @return aktuellen ToDoListManager
     */
    public static ToDoListManager getInstance() {
        //neue Instanz wird erstellt, wenn es noch keine gibt.
        if (instance == null) {
            instance = new ToDoListManager();
            log.info("ToDoListManager created");
        }
        log.info("Returning current ToDoListManager");
        return instance;
    }

    /**
     * Entfernt alle Objekte aus der Map die mit dem gewählten ToDo übereinstimmen
     *
     * @param toDo ToDo, dass gelöscht werden soll
     */
    public void removeToDo(IToDo toDo) {
        log.info("Removing toDo: " + toDo);

        // Durchläuft alle Listen in der HashMap
        for (Map.Entry<String, List<IToDo>> entry : mapToDos.entrySet()) {
            List<IToDo> toDoList = entry.getValue();

            // Löscht jedes Todo, das dem gewählten entspricht
            for (int i = 0; i < toDoList.size(); i++) {
                if (toDoList.get(i).equals(toDo)) {
                    toDoList.remove(i);
                }
            }
        }
    }

    /**
     * Gibt alle ToDos auf der Map zurück, die RecurringToDos sind.
     * @return Liste aller RecurringToDos.
     */
    private List<IToDo> getRecurringToDos() {
        List<IToDo> recurringToDoList = new ArrayList<>();
        for (List<IToDo> entry : mapToDos.values()) {
            for (IToDo todo : entry) {
                if (todo.getType().equals("RecurringToDo")) {
                    recurringToDoList.add(todo);
                }
            }
        }
        return recurringToDoList;
    }

    /**
     * Entfernt eine Kategorie bzw. einen Key von der Map.
     *
     * @param category Key, der entfernt werden soll
     */
    public void removeKey(String category) {
        mapToDos.remove(category);
    }

    /**
     * Gibt alle ToDos zurück.
     *
     * @return Alle gespeicherten ToDos.
     */
    public List<IToDo> getAllTodos() {
        return new ArrayList<>(allToDos);
    }

    /**
     * Setzt den Status eines ToDos auf completed.
     *
     * @param toDo ToDo, dass erledigt wurde
     */
    public void completeToDo(IToDo toDo) {
        toDo.complete();
    }

    /**
     * Setzt den Status eines ToDos auf uncompleted.
     *
     * @param toDo ToDo, dass nicht erledigt wurde
     */
    public void uncompleteToDo(IToDo toDo) {
        toDo.uncomplete();
    }


    /**
     * Ändert den Namen eines ToDos.
     *
     * @param toDo ToDo, dass geändert wird
     * @param name Neuer Name
     */
    public void updateToDoName(IToDo toDo, String name) {
        toDo.setName(name);
    }

    /**
     * Ändert die Priorität eines ToDos.
     *
     * @param toDo     ToDo, dass geändert wird
     * @param priority Neue Priorität
     */
    public void updateToDoPriority(IToDo toDo, Priority priority) {
        toDo.setPriority(priority);
    }

    /**
     * Ändert das DueDate eines ToDos oder fügt eins hinzu.
     *
     * @param toDo    ToDo, dass bearbeitet wird
     * @param dueDate Neues Fälligkeitsdatum
     * @throws InvalidDueDateException wird geworfen, wenn DueDate in der Vergangenheit liegt
     */
    public void updateToDoDueDate(IToDo toDo, LocalDate dueDate) throws InvalidDueDateException {
        toDo.setDueDate(dueDate);
    }

    /**
     * Ändert das Intervall eines ToDos, wenn es ein RecurringToDo ist.
     *
     * @param toDo     ToDo, dass bearbeitet wird.
     * @param interval Neues Intervall.
     */
    public void updateToDoInterval(IToDo toDo, int interval) {
        toDo.setInterval(interval);
    }


    /**
     * Ersetzt ein altes ToDo mit einem Neuen überall, wo es vorkommt.
     *
     * @param oldToDo ToDo, dass ersetzt werden soll
     * @param newToDo ToDo, mit dem das Alte ersetzt wird
     */
    public void replaceToDo(IToDo oldToDo, IToDo newToDo) {
        log.info("Replacing todo: " + oldToDo + " to " + newToDo);

        // Durchläuft alle Listen in der HashMap
        for (Map.Entry<String, List<IToDo>> entry : mapToDos.entrySet()) {
            List<IToDo> toDoList = entry.getValue();

            // Ersetzt jedes Vorkommen von oldToDo durch newToDo
            for (int i = 0; i < toDoList.size(); i++) {
                if (toDoList.get(i).equals(oldToDo)) {
                    toDoList.set(i, newToDo);
                }
            }
        }
    }

    /**
     * Ändert die Anzahl an Wiederholungen und ändert dabei, wenn nötig, den ToDo-Typ.
     * Dafür wird das alte ToDo durch ein neues ToDo mit dem entsprechendem Typ und der neuen
     * Wiederholungsanzahl ersetzt.
     *
     * @param todo        ToDo, dessen Wiederholungen geändert werden
     * @param repetitions Neue Wiederholungsanzahl
     * @throws InvalidRepetitionsException Wird geworfen, wenn die repetitions < 1
     * @throws InvalidDueDateException     Wird geworfen, wenn das DueDate in der Vergangenheit liegt
     */
    public void updateToDoRepetitions(IToDo todo, int repetitions) throws InvalidRepetitionsException, InvalidDueDateException {
        /*
        Das Todo war ein SimpleToDo und soll zu einem RecurringToDo werden ODER
        das Todo war ein RecurringToDo und soll zu einem SimpleToDo werden
         */
        if (todo.getRepetitions() == 1 && repetitions > 1 || (todo.getRepetitions() > 1 && repetitions == 1)) {
            //ohne DueDate
            if (todo.getDueDate() == null) {
                this.replaceToDo(todo, ToDoFactory.createToDo(todo.getName(), repetitions, todo.getPriority(), todo.getInterval()));
                //mit DueDate
            } else {
                this.replaceToDo(todo, ToDoFactory.createToDoWithDueDate(todo.getName(), repetitions, todo.getPriority(), todo.getDueDate(), todo.getInterval()));
            }
            //Die Art des Todos bleibt dieselbe
        } else if (todo.getRepetitions() == 1 && repetitions == 1 || (todo.getRepetitions() > 1 && repetitions > 2)) {
            todo.setRepetitions(repetitions);
        } else {
            log.error("Repetitions are under one:" + repetitions);
            throw new InvalidRepetitionsException("Repetitions are under one: " + repetitions);
        }
    }


    /**
     * Sortiert eine ToDo-Liste nach Priorität,
     * beginnend mit der höchsten Priorität und endend mit der neutralen.
     * @param toDoList Liste die sortiert werden soll.
     * @return die sortierte Liste.
     */
    public List<IToDo> sortPriority(List<IToDo> toDoList) {
        log.info("Sorting by priority");
        return toDoList.stream()
                .sorted(Comparator.comparing(IToDo::getPriority).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Sortiert eine ToDo-Liste nach Fälligkeitsdatum, je näher das Fälligkeitsdatum
     * am heutigen Datum, desto früher kommt das ToDo in der Liste.
     * ToDos ohne DueDate kommen an das Ende.
     * @param toDoList Liste die sortiert werden soll
     * @return die sortierte Liste.
     */
    public List<IToDo> sortDueDate(List<IToDo> toDoList) {
        log.info("Sorting by dueDate");
        return toDoList.stream()
                .sorted(Comparator.comparing(IToDo::getDueDate,Comparator.nullsLast(Comparator.naturalOrder())))
                .collect(Collectors.toList());
    }


    /**
     *  Diese Methode initialisiert die Map und die Liste aller ToDos neu, damit sie leer sind.
     */
    public void reset(){
        this.mapToDos = new HashMap<>();
        this.allToDos = new ArrayList<>();
        mapToDos.put("Alle", allToDos);
    }

}

