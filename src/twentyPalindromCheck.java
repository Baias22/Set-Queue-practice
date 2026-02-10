import java.util.ArrayDeque;
public class twentyPalindromCheck {
    public static void main(String[] args) {

        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.offer(1);
        deque.offer(1);
        deque.offer(1);
        deque.offer(1);
        deque.offer(1);
        if (isPalindrome(deque)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not palindrome");
        }
    }
            public static boolean isPalindrome(ArrayDeque<Integer> deque) {
                while(deque.size()>1){
                      int first =  deque.poll();
                     int last =  deque.pollLast();
                        if(first!=last){
                            return false;
                        }
            }
                    return true;}
    }
