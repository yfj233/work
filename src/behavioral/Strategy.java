package behavioral;

interface SortStrategy { void sort(int[] arr); }
class BubbleSort implements SortStrategy {
    public void sort(int[] arr) { System.out.println("BubbleSort"); }
}
class QuickSort implements SortStrategy {
    public void sort(int[] arr) { System.out.println("QuickSort"); }
}
class Sorter {
    private SortStrategy strategy;
    public void setStrategy(SortStrategy strategy) { this.strategy = strategy; }
    public void sort(int[] arr) { strategy.sort(arr); }
}

public class Strategy {
    public static void main(String[] args) {
        Sorter sorter = new Sorter();
        sorter.setStrategy(new QuickSort());
        sorter.sort(new int[]{});
    }
}