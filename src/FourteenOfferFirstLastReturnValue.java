import java.util.ArrayDeque;
public class FourteenOfferFirstLastReturnValue {
    public static void main(String[] args) {
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.addFirst(1);
        queue.addLast(2);

        queue.addLast(100);

       System.out.println(queue.offerFirst(0));
        System.out.println(queue.offerLast(999));
        System.out.println(queue);

    }
}