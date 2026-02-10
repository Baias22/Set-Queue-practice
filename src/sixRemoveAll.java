import java.util.HashSet;

public class sixRemoveAll {
    public static void main(String[] args) {
        HashSet<Integer> setA= new HashSet<>();
        setA.add(1);
        setA.add(2);
        setA.add(3);

        HashSet<Integer> setB= new HashSet<>();
        setB.add(4);
        setB.add(1);
        setB.add(3);

        setA.removeAll(setB);
        System.out.println(setA);
    }
}