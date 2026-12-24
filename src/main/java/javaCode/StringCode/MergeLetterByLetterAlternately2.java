package main.java.javaCode.StringCode;

public class MergeLetterByLetterAlternately2 {
    public static void main(String[] args) {
        String s = "Ram Jam";
        String split[] = s.split(" ");
        String w1 = split[0];
        String w2 = split[1];
        String res = "";
        int maxLen = w1.length() + w2.length();
        for (int i = 0; i < maxLen; i++) {
            if (i < w1.length()) {
                res = res + w1.charAt(i);
            }
            if (i < w2.length()) {
                res += w2.charAt(i);
            }
        }
        System.out.println(res);
    }
}
