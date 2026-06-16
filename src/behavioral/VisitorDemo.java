package behavioral;

interface Element { void accept(Visitor v); }
class Book implements Element {
    public void accept(Visitor v) { v.visit(this); }
}
interface Visitor { void visit(Book book); }
class PrintVisitor implements Visitor {
    public void visit(Book book) { System.out.println("Visiting Book"); }
}

public class VisitorDemo {
    public static void main(String[] args) {
        Element book = new Book();
        Visitor visitor = new PrintVisitor();
        book.accept(visitor);
    }
}