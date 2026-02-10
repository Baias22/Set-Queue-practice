import java.util.ArrayDeque;
public class eighteenIsEmptySize {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        System.out.println("Original deque: "+ deque);

        deque.offer(100);
        System.out.println("current deque: " + deque);
        System.out.println("Empty ? :"+deque.isEmpty());
        System.out.println("current size: "+deque.size());

        deque.offer(99);
        System.out.println("current deque: " + deque);
        System.out.println("Empty ? :"+deque.isEmpty());
        System.out.println("current size: "+deque.size());

        deque.offer(20);
        System.out.println("current deque: " + deque);
        System.out.println("Empty ? :"+deque.isEmpty());
        System.out.println("current size: "+deque.size());

        deque.remove();
        System.out.println("current deque: " + deque);
        System.out.println( "Empty ? :"+deque.isEmpty());
        System.out.println("current size: "+deque.size());

        deque.remove();
        System.out.println("current deque: " + deque);
        System.out.println( "Empty ? :"+deque.isEmpty());
        System.out.println("current size: "+deque.size());

}
}