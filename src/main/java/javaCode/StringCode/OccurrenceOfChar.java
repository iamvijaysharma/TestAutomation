package main.java.javaCode.StringCode;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class OccurrenceOfChar {
    //This will count of occurrence of each char in string
    public static void main(String[] args) {
        OccurrenceOfChar oc = new OccurrenceOfChar();
//        oc.withoutCollection();
//        oc.withCollection();
        oc.withLogic();
    }

    String s = "Automation Tester for web";

    public void withoutCollection() {
        s = s.toLowerCase();
        char ch[] = s.toCharArray();
        int count = 0;
        Map<Character, Integer> map = new TreeMap<>();
        for (int i = 0; i < s.length(); i++) {
            count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (ch[i] == ch[j]) {
                    count++;
                }
            }
            map.put(ch[i], count);
        }
        System.out.println(map);
    }

    public void withCollection() {
        Map<Character, Integer> m = new HashMap<>();
        for (char c : s.toCharArray()) {
            m.put(c, m.getOrDefault(c, 0) + 1);
        }
        System.out.println(m);
    }

    public void withLogic() {
        int count[] = new int[256];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i)]++;
        }
        for (int i = 0; i < 256; i++) {
            if (count[i] >= 1) {
                System.out.println((char) i + "=" + count[i]);
            }
        }
    }
}


