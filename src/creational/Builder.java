package creational;

class Computer {
    private String cpu; private String ram;
    public void setCpu(String cpu) { this.cpu = cpu; }
    public void setRam(String ram) { this.ram = ram; }
    public String toString() { return "Computer{" + cpu + ", " + ram + "}"; }
}
interface ComputerBuilder {
    void buildCpu(); void buildRam();
    Computer getResult();
}
class GamingComputerBuilder implements ComputerBuilder {
    private Computer computer = new Computer();
    public void buildCpu() { computer.setCpu("Intel i9"); }
    public void buildRam() { computer.setRam("32GB"); }
    public Computer getResult() { return computer; }
}
class Director {
    public void construct(ComputerBuilder builder) {
        builder.buildCpu();
        builder.buildRam();
    }
}

public class Builder {
    public static void main(String[] args) {
        Director director = new Director();
        ComputerBuilder builder = new GamingComputerBuilder();
        director.construct(builder);
        Computer pc = builder.getResult();
        System.out.println(pc);
    }
}