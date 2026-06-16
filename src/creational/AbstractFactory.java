package creational;

interface Button { void paint(); }
interface Checkbox { void check(); }
class WinButton implements Button { public void paint() { System.out.println("Win Button"); } }
class WinCheckbox implements Checkbox { public void check() { System.out.println("Win Checkbox"); } }
interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}
class WinFactory implements GUIFactory {
    public Button createButton() { return new WinButton(); }
    public Checkbox createCheckbox() { return new WinCheckbox(); }
}

public class AbstractFactory {
    public static void main(String[] args) {
        GUIFactory factory = new WinFactory();
        Button btn = factory.createButton();
        Checkbox cb = factory.createCheckbox();
        btn.paint();
        cb.check();
    }
}