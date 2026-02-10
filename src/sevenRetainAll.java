import java.util.HashSet;
public class sevenRetainAll {
    public static void main(String[] args) {
        HashSet<Integer> setA = new HashSet<>();
        setA.add(1);
        setA.add(2);
        setA.add(3);

        HashSet<Integer> setB = new HashSet<>();
        setB.add(4);
        setB.add(5);
        setB.add(3);
        setA.retainAll(setB);
        System.out.println("retained elements : "+setA);
    }
}