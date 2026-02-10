import java.util.ArrayDeque;

public class elevenArrayDeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        queue.offer(14);
        queue.offer(0);
        queue.offer(24);
       System.out.println( queue.peek());
while(!queue.isEmpty()) {
    System.out.println(queue.poll());
}
System.out.println(queue);
    }
}