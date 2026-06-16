package behavioral;

interface Expression { boolean interpret(String context); }
class TerminalExpression implements Expression {
    private String data;
    public TerminalExpression(String data) { this.data = data; }
    public boolean interpret(String context) { return context.contains(data); }
}
class OrExpression implements Expression {
    private Expression expr1, expr2;
    public OrExpression(Expression e1, Expression e2) { expr1 = e1; expr2 = e2; }
    public boolean interpret(String context) { return expr1.interpret(context) || expr2.interpret(context); }
}

public class Interpreter {
    public static void main(String[] args) {
        Expression isJava = new TerminalExpression("Java");
        Expression isPython = new TerminalExpression("Python");
        Expression orExpr = new OrExpression(isJava, isPython);
        System.out.println(orExpr.interpret("I like Java"));  // true
        System.out.println(orExpr.interpret("I like C++"));   // false
    }
}