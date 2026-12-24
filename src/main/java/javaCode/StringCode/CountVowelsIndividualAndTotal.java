package main.java.javaCode.StringCode;

import java.util.HashMap;

public class CountVowelsIndividualAndTotal {
    public static void main(String[] args) {
        String s = "automation is done functional tester";
        char ch[] = s.toCharArray();
        int count = 0;
        int t = 0;
        HashMap<Character, Integer> m = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (ch[i] == ch[j]) {
                    count++;
                }
            }
            if (ch[i] == 'a' | ch[i] == 'e' | ch[i] == 'i' | ch[i] == 'o' | ch[i] == 'u') {
                m.put(ch[i], count);
                t++;
            }
        }
        System.out.println(m);
        System.out.println(t);
    }
}
