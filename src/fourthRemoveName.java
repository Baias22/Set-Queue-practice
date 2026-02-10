import java.util.HashSet;
public class fourthRemoveName {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        names.add("Baias");
        names.add("Mansur");
        names.add("Zhannat");
        names.add("Mura");
        names.add("Kamila Valieva");

        boolean removed = names.remove("Baias");
        System.out.println("Removal of Baias succeeded  ? " + removed);
        System.out.println("Amount of names : "+names.size());
        System.out.println("New List of names: " + names);

    }
}