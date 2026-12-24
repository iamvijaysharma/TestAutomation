package main.java.javaCode.StringCode;

public class ReplacePattern {
    public static void main(String[] args) {
        String s = "Tomorrow";
        int count = 0;
        String res = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'o') {
                count++;
                for (int j = 0; j < count; j++) {
                    res = res + '$';
                }
            } else {
                res = res + ch;
            }
        }
        System.out.println(res);
    }
}
