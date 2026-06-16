package structural;
interface Image { void display(); }
class RealImage implements Image {
    private String file;
    public RealImage(String file) { this.file = file; load(); }
    private void load() { System.out.println("Loading " + file); }
    public void display() { System.out.println("Displaying " + file); }
}
class ProxyImage implements Image {
    private RealImage realImage;
    private String file;
    public ProxyImage(String file) { this.file = file; }
    public void display() {
        if (realImage == null) realImage = new RealImage(file);
        realImage.display();
    }
}

public class Proxy {
    public static void main(String[] args) {
        Image img = new ProxyImage("test.jpg");
        img.display(); // 加载并显示
        img.display(); // 只显示
    }
}