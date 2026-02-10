import java.util.ArrayDeque;

public class seventeenRemoveFirstLastOccurrence {
    public static void main(String[] args) {
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.add("a");
        deque.add("b");
        deque.add("c");
        deque.add("b");
        deque.add("a");
        System.out.println(" Original deque : " +deque);
        deque.removeFirstOccurrence("b");
        System.out.println(" After removing the first b : " +deque);
        deque.removeLastOccurrence("a");
        System.out.println(" After removing the last a : " +deque);
    }
}