import java.util.ArrayDeque;
public class twelveStack {
    public static void main(String[] args) {
        ArrayDeque<Integer> queue = new ArrayDeque<>();
queue.push(12);
        queue.push(204);
        queue.push(98);
        queue.push(12);
        queue.push(87);
        System.out.println("original arrayQueue : "+queue);
        System.out.println( queue.pop());
        System.out.println( queue);
        System.out.println(queue.peek());
        System.out.println(queue);
    }
}