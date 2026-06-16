package structural;

import java.util.HashMap;
import java.util.Map;
interface CharacterFlyweight { void display(String font); }
class ConcreteCharacter implements CharacterFlyweight {
    private char symbol;
    public ConcreteCharacter(char symbol) { this.symbol = symbol; }
    public void display(String font) { System.out.println(symbol + " in " + font); }
}
class CharacterFactory {
    private static Map<Character, ConcreteCharacter> pool = new HashMap<>();
    public static ConcreteCharacter getCharacter(char c) {
        pool.putIfAbsent(c, new ConcreteCharacter(c));
        return pool.get(c);
    }
}

public class Flyweight {
    public static void main(String[] args) {
        ConcreteCharacter c1 = CharacterFactory.getCharacter('A');
        ConcreteCharacter c2 = CharacterFactory.getCharacter('A');
        System.out.println(c1 == c2); // true
        c1.display("Arial");
    }
}