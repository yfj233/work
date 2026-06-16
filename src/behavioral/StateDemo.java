package behavioral;

interface State { void handle(); }
class ConcreteStateA implements State { public void handle() { System.out.println("State A"); } }
class ConcreteStateB implements State { public void handle() { System.out.println("State B"); } }
class Context {
    private State state;
    public void setState(State s) { this.state = s; }
    public void request() { state.handle(); }
}

public class StateDemo {
    public static void main(String[] args) {
        Context ctx = new Context();
        ctx.setState(new ConcreteStateA());
        ctx.request(); // State A
        ctx.setState(new ConcreteStateB());
        ctx.request(); // State B
    }
}