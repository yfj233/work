package behavioral;

import java.util.ArrayList;
import java.util.List;
interface Observer1 { void update(String message); }
class ConcreteObserver implements Observer1 {
    private String name;
    public ConcreteObserver(String name) { this.name = name; }
    public void update(String msg) { System.out.println(name + " received: " + msg); }
}
class Subject {
    private List<Observer1> observers = new ArrayList<>();
    public void attach(Observer1 o) { observers.add(o); }
    public void notifyObservers(String msg) { observers.forEach(o -> o.update(msg)); }
}

public class Observer {
    public static void main(String[] args) {
        Subject subject = new Subject();
        subject.attach(new ConcreteObserver("A"));
        subject.attach(new ConcreteObserver("B"));
        subject.notifyObservers("Hello");
    }
}