package creational;

class Sheep implements Cloneable {
    private String name;
    public Sheep(String name) { this.name = name; }
    public void setName(String name) { this.name = name; }
    public Sheep clone() {
        try { return (Sheep) super.clone(); } catch (CloneNotSupportedException e) { return null; }
    }
    public String toString() { return "Sheep{" + name + "}"; }
}

public class Prototype {
    public static void main(String[] args) {
        Sheep original = new Sheep("Dolly");
        Sheep clone = original.clone();
        clone.setName("Dolly2");
        System.out.println(original + " " + clone);
    }
}
