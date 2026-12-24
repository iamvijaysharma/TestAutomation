package main.java.javaCode.StringCode;

public class SecLongestWord {
    public static void main(String[] args) {
        String s = "Automation Tester for web";
        String split[] = s.split(" ");
        String longest = "";
        String secLogents = "";
        for (String w : split) {
            if (w.length() > longest.length()) {
                secLogents = longest;
                longest = w;
            } else if (w.length() > secLogents.length() && !w.equals(longest)) {
                secLogents = w;
            }
        }
        System.out.println(secLogents);
        System.out.println(secLogents.length());
    }
}
