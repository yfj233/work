package structural;

class CPU { public void start() { System.out.println("CPU start"); } }
class Memory { public void load() { System.out.println("Memory load"); } }
class HardDrive { public void read() { System.out.println("HDD read"); } }
class ComputerFacade {
    private CPU cpu = new CPU();
    private Memory mem = new Memory();
    private HardDrive hdd = new HardDrive();
    public void start() {
        cpu.start(); mem.load(); hdd.read();
        System.out.println("Computer started");
    }
}

public class Facade {
    public static void main(String[] args) {
        ComputerFacade computer = new ComputerFacade();
        computer.start();
    }
}
