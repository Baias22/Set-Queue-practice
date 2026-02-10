import java.util.HashSet;

import java.util.*;
public class nineSplitedSentance {
    public static void main(String[] args) {
        String sentence = ("I love love myself");
        String[] words = sentence.split(" ");
        HashSet<String> name = new HashSet<>(Arrays.asList(words));
System.out.println("unique elements: "+name);
    }
}