package main.java.javaCode.StringCode;

import java.util.HashSet;
import java.util.Set;

public class Pangram {
    public static void main(String[] args) {
        pangram("A quick brown fox jumps over the lazy dog");
    }
    public static void pangram(String s){
        s=s.toLowerCase();
        Set<Character> set=new HashSet<>();
        for (char c:s.toCharArray()){
            if(c>='a'&c<='z'){
                set.add(c);
            }
        }
        System.out.println(set.size()==26? "Pangram":"Not a Pangram");
    }
}
