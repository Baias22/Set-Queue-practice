import java.util.HashSet;
public class fiveAddingSets {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        HashSet<Integer> set1 = new HashSet<>();
        set1.add(5);
        set1.add(1);
        set1.add(0);
        set.addAll(set1);
        System.out.println("New set: " +set);
    }
}