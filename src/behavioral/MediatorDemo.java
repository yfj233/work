package behavioral;

interface Mediator { void notify(String msg); }
class ConcreteMediator implements Mediator {
    private Colleague colleagueA;
    public void setColleagueA(Colleague a) { colleagueA = a; }
    public void notify(String msg) { colleagueA.receive(msg); }
}
abstract class Colleague {
    protected Mediator mediator;
    public Colleague(Mediator m) { mediator = m; }
    public abstract void receive(String msg);
}
class ConcreteColleagueA extends Colleague {
    public ConcreteColleagueA(Mediator m) { super(m); }
    public void receive(String msg) { System.out.println("A received: " + msg); }
}

public class MediatorDemo {
    public static void main(String[] args) {
        ConcreteMediator mediator = new ConcreteMediator();
        ConcreteColleagueA a = new ConcreteColleagueA(mediator);
        mediator.setColleagueA(a);
        mediator.notify("Hello");
    }
}