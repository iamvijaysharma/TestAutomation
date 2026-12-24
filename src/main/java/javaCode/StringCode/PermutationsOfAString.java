package main.java.javaCode.StringCode;

public class PermutationsOfAString {
    public static void main(String[] args) {
        String input="abc";
        permutation(input,"");
    }
    public static void permutation(String s,String prefix) {

        if (s.length() == 0) {
            System.out.println(prefix);
        } else{
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                String remain = s.substring(0, i) + s.substring(i + 1);
                permutation(remain, prefix + ch);
            }
    }
    }
}
