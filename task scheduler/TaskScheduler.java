import java.util.ArrayList;
import java.util.List;

public class TaskScheduler {
    List<Observer> observers= new ArrayList<>();

    void registerObserver(Observer observer){
        observers.add(observer);
    }
    void removeObserver(Observer observer){
        int index=observers.indexOf(observer);
        observers.remove(index);
    }
    void notifyObserver(String taskName){
        for(Observer observer: observers){
            observer.update(taskName);
        }
    }
    void completeTask(String taskName){
        System.out.println("Task Completed - Notify the subscribers");
        notifyObserver(taskName);
    }
}
