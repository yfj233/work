package behavioral;

abstract class Logger {
    public static int INFO = 1, DEBUG = 2, ERROR = 3;
    protected int level;
    protected Logger next;
    public void setNext(Logger next) { this.next = next; }
    public void log(int level, String msg) {
        if (this.level <= level) write(msg);
        if (next != null) next.log(level, msg);
    }
    abstract void write(String msg);
}
class ConsoleLogger extends Logger {
    public ConsoleLogger(int level) { this.level = level; }
    void write(String msg) { System.out.println("Console: " + msg); }
}

public class ChainOfResponsibility {
    public static void main(String[] args) {
        Logger logger = new ConsoleLogger(Logger.INFO);
        logger.log(Logger.INFO, "Info message");
    }
}