package main.java.javaCode.StringCode;

import java.util.Arrays;

public class SortString1 {
    public static void main(String[] args) {
        String a="zebra";
        sortString(a);
    }
    public static void sortString(String s){
        char ch[]=s.toCharArray();
        Arrays.sort(ch);
        System.out.println(ch);
    }
}
