package main.java.javaCode.StringCode;

public class SumOfString {
    public static void main(String[] args) {
        String s="6789";
        int sum=0;
        for (int i = 0; i < s.length(); i++) {
            sum+=s.charAt(i)-'0';//converting char digit to int digit
        }
        System.out.println(sum);
    }
}
