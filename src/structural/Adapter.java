package structural;

class LegacyRectangle {
    public void draw(int x, int y, int w, int h) {
        System.out.println("Legacy draw: " + x + "," + y + " " + w + "x" + h);
    }
}
interface Shape {
    void draw(int x, int y, int width, int height);
}
class RectangleAdapter implements Shape {
    private LegacyRectangle adaptee = new LegacyRectangle();
    public void draw(int x, int y, int width, int height) {
        adaptee.draw(x, y, width, height);
    }
}

public class Adapter {
    public static void main(String[] args) {
        Shape shape = new RectangleAdapter();
        shape.draw(10, 20, 100, 200);
    }
}
