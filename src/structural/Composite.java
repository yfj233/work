package structural;

import java.util.ArrayList;
import java.util.List;
interface Graphic { void draw(); }
class Circle implements Graphic {
    public void draw() { System.out.println("Circle"); }
}
class CompositeGraphic implements Graphic {
    private List<Graphic> children = new ArrayList<>();
    public void add(Graphic g) { children.add(g); }
    public void draw() { children.forEach(Graphic::draw); }
}

public class Composite {
    public static void main(String[] args) {
        CompositeGraphic composite = new CompositeGraphic();
        composite.add(new Circle());
        composite.add(new Circle());
        composite.draw(); // 两个Circle
    }
}