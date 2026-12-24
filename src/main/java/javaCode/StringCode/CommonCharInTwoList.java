package main.java.javaCode.StringCode;

import java.util.*;

public class CommonCharInTwoList {
    public static void main(String[] args) {
        List<Character> c1 = Arrays.asList('a', 'b', 'c');
        List<Character> c2 = Arrays.asList('c', 'd', 'c');
        Set<Character> s = new HashSet<>(c1);
        for (Character c : c2) {
            if (s.contains(c)) {
                System.out.println(c);
            }
        }

    }
}
