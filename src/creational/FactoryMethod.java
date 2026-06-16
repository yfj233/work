package creational;

interface Product { void use(); }
class ConcreteProductA implements Product {
    public void use() { System.out.println("Using Product A"); }
}
abstract class Factory {
    public abstract Product createProduct();
}
class ConcreteFactoryA extends Factory {
    public Product createProduct() { return new ConcreteProductA(); }
}

public class FactoryMethod {
    public static void main(String[] args) {
        Factory factory = new ConcreteFactoryA();
        Product p = factory.createProduct();
        p.use();
    }
}