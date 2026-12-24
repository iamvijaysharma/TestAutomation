package main.java.javaCode.collection;

import java.util.HashMap;
import java.util.Map;

public class FindDuplicate {
    public static void main(String[] args) {
        String s = "automation";
        Map<Character, Integer> m = new HashMap<>();
        for (char ch : s.toCharArray()) {
            m.put(ch, m.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : m.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }
    }
}
