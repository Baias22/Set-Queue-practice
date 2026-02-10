import java.util.ArrayDeque;

public class nineteenClearDeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.offer(1);
        deque.offer(2);
        deque.offer(3);
        deque.offer(4);
        deque.offer(5);
        System.out.println("original deque  : " +deque);

        deque.clear();
        System.out.println("peek after claer : " +deque.peek());

        System.out.println("Empty ? : "+deque.isEmpty());
    }
}