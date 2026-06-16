package behavioral;

import java.util.Iterator;
class NameRepository implements Iterable<String> {
    private String[] names = {"Alice", "Bob"};
    public Iterator<String> iterator() {
        return new Iterator<String>() {
            int index = 0;
            public boolean hasNext() { return index < names.length; }
            public String next() { return names[index++]; }
        };
    }
}

public class IteratorDemo {
    public static void main(String[] args) {
        NameRepository repo = new NameRepository();
        for (String name : repo) System.out.println(name);
    }
}