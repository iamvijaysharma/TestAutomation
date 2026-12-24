package main.java.javaCode.StringCode;

import java.util.HashMap;
import java.util.Map;

public class DuplicateChar {
    public static void main(String[] args) {
        DuplicateChar dc = new DuplicateChar();
//        dc.withoutPredefine();
//        dc.withPredefine();
        dc.withCompareMethod();
    }

    String s = "automation tester";

    public void withoutPredefine() {
        s = s.replaceAll(" ", "");
        s = s.toLowerCase();
        //256 can hold counts for each possible ASCII character.
        int count[] = new int[256];
        System.out.println(s);
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            count[ch]++;
        }
        for (int i = 0; i < 256; i++) {
            if (count[i] > 1) {
                System.out.println((char) i + "=" + count[i]);
            }
        }
    }

    public void withPredefine() {
        Map<Character, Integer> m = new HashMap<>();
        for (char c : s.toCharArray()) {
            m.put(c, m.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> e : m.entrySet()) {
            if (e.getValue() > 1) {
                System.out.println(e.getKey() + "=" + e.getValue());
            }
        }
    }

    public void withCompareMethod() {
        char ch[] = s.toCharArray();
        int count = 0;
        Map<Character, Integer> m = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (ch[i] == ch[j]) {
                    count++;
                }
            }
            if (count > 1) {
                m.put(ch[i], count);
            }
        }
        System.out.println(m);
    }
}
