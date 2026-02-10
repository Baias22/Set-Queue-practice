import java.util.ArrayDeque;
public class thirteenAddFirstLast {
    public static void main(String[] args) {
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.addFirst(1);
        queue.addLast(2);
        queue.addFirst(0);

        System.out.println("queue: "+ queue);
        System.out.println("Iterating through queue:");
        for (Integer aaaa : queue) {
            System.out.println(aaaa);


        }
    }
}