package Model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Dieser Thread gibt auf der Konsole 1 000 000 Mal die gewünschte Nachricht als Erinnerung aus.
 */
public class ToDoReminderThread implements Runnable{
    private String message;

    private static final Logger log = LogManager.getLogger(ToDoReminderThread.class);

    /**
     * Konstruktor des Threads.
     * @param message Nachricht, die der Thread ausgeben soll.
     */
    public ToDoReminderThread(String message){
        this.message = message;
    }

    /**
     * Diese Methode druckt eine Million Mal die gewünschte Nachricht aus.
     */
    public void printMessage(){
        log.info("Start Printing");
        for (int i = 1; i <= 1000000; i++) {
            System.out.println(i + ". Erinnerung: " + message);
        }
    }

    @Override
    public void run() {
        printMessage();
    }

}
