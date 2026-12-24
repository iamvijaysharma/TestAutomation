package main.java.javaCode.StringCode;

import java.util.Arrays;

public class SortStringWithSamePosition {
    public static void main(String[] args) {
        String s="Automation Tester For Web";
        s=s.toLowerCase();
        String split[]=s.split(" ");
        String res="";
        for (int i = 0; i < split.length; i++) {
            char ch[]=split[i].toCharArray();
            Arrays.sort(ch);
            res=res+new String(ch)+" ";
        }
        System.out.println(res);
    }
}
