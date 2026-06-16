package structural;

interface Device { void turnOn(); void turnOff(); }
class TV implements Device {
    public void turnOn() { System.out.println("TV on"); }
    public void turnOff() { System.out.println("TV off"); }
}
abstract class RemoteControl {
    protected Device device;
    public RemoteControl(Device device) { this.device = device; }
    public abstract void togglePower();
}
class BasicRemote extends RemoteControl {
    public BasicRemote(Device device) { super(device); }
    public void togglePower() { System.out.print("BasicRemote: "); device.turnOn(); }
}

public class Bridge {
    public static void main(String[] args) {
        Device tv = new TV();
        RemoteControl remote = new BasicRemote(tv);
        remote.togglePower();
    }
}