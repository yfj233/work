package behavioral;

abstract class Game {
    abstract void initialize();
    abstract void startPlay();
    abstract void endPlay();
    public final void play() {
        initialize();
        startPlay();
        endPlay();
    }
}
class Cricket extends Game {
    void initialize() { System.out.println("Cricket init"); }
    void startPlay() { System.out.println("Cricket start"); }
    void endPlay() { System.out.println("Cricket end"); }
}

public class TemplateMethod {
    public static void main(String[] args) {
        Game game = new Cricket();
        game.play();
    }
}
