import java.util.HashSet;
import java.util.*;
public class tenApples {
    public static void main(String[] args) {
        HashSet<String> words = new HashSet<>();
        String [] apples = {"Apple", "apple", "APPLE"};
        for (int i=0;i<apples.length;i++) {
            words.add(apples[i].toLowerCase());
    }
        System.out.println(words);
}
}