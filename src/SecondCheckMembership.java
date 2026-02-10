import java.util.HashSet;
public class SecondCheckMembership {

    static HashSet<String> allowedUsers = new HashSet<>();

    public static boolean isAllowed(String name) {
        return allowedUsers.contains(name);
    }

    public static void main(String[] args) {

        allowedUsers.add("Ali");
        allowedUsers.add("Sara");
        allowedUsers.add("John");

        System.out.println(isAllowed("Ali"));
        System.out.println(isAllowed("Tom"));
    }
}

