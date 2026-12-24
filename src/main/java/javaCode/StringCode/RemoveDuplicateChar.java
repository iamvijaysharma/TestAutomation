package main.java.javaCode.StringCode;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateChar {
    public static void main(String[] args) {
        RemoveDuplicateChar rd = new RemoveDuplicateChar();
//        rd.usingContains();
//        rd.usingIndexOf();
        rd.usingCollection();
    }

    String s = "Automation Tester for web", res = "";

    public void usingContains() {
        s = s.toLowerCase();
        for (int i = 0; i < s.length(); i++) {
            String ch = "" + s.charAt(i);
            if (res.contains(ch)) {
                continue;
            }
            res = res + ch;
        }
        System.out.println(res);
    }

    public void usingIndexOf() {
        s = s.toLowerCase();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (res.indexOf(ch) == -1) {
                res = res + ch;
            }
        }
        System.out.println(res);
    }

    public void usingCollection() {
        s = s.toLowerCase();
        Set<Character> set = new LinkedHashSet<>();
        for (char ch : s.toCharArray()) {
            set.add(ch);
        }
        for (char c : set) {
            System.out.print(c);
        }
    }
}
