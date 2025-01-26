package Model;

public class ToDoReminderThread implements Runnable{
    private String message;

    public ToDoReminderThread(String message){
        this.message = message;
    }

    public void printMessage(){
        for (int i = 1; i <= 1000000; i++) {
            System.out.println(i + ". Erinnerung: " + message);
        }
    }

    @Override
    public void run() {
        printMessage();
    }

}
