import java.util.ArrayDeque;

public class fifteenPeekVariants {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.add(0);
        deque.add(1);
        deque.add(2);
        deque.add(3);
        deque.add(4);

        System.out.println(deque.peek());
        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());
        System.out.println(deque);

        ArrayDeque<Integer> empty= new ArrayDeque<>();
        System.out.println(empty.peek());
        System.out.println(empty.peekFirst());
        System.out.println(empty.peekLast());
        System.out.println(empty);
    }
}