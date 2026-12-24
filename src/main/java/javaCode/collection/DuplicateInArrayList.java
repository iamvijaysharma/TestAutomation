package main.java.javaCode.collection;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class DuplicateInArrayList {
    public static void main(String[] args) {
        List<Integer>ls= Arrays.asList(2,4,5,2,4,2);
        HashSet<Integer>seen=new HashSet<>();
        HashSet<Integer>duplicate=new HashSet<>();
        for(int ar:ls){
            if(!seen.add(ar)){
                duplicate.add(ar);
            }
        }
        System.out.println(duplicate);
    }
}
