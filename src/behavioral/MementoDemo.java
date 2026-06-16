package behavioral;

class Memento {
    private String state;
    public Memento(String state) { this.state = state; }
    public String getState() { return state; }
}
class Originator {
    private String state;
    public void setState(String s) { state = s; }
    public Memento save() { return new Memento(state); }
    public void restore(Memento m) { state = m.getState(); }
    public String getState() { return state; }
}
class Caretaker {
    private Memento memento;
    public void saveMemento(Memento m) { this.memento = m; }
    public Memento getMemento() { return memento; }
}

public class MementoDemo {
    public static void main(String[] args) {
        Originator originator = new Originator();
        originator.setState("State1");
        Caretaker caretaker = new Caretaker();
        caretaker.saveMemento(originator.save());
        originator.setState("State2");
        originator.restore(caretaker.getMemento());
        System.out.println(originator.getState()); // State1
    }
}