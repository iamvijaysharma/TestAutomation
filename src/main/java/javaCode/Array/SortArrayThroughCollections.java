package main.java.javaCode.Array;

import java.util.*;

public class SortArrayThroughCollections {
    public static void main(String[] args) {
        Integer a[]={3,2,6,8};
        List<Integer>li = Arrays.asList(a);
        Collections.sort(li);
        System.out.println("Ascending order:"+li);
        Collections.sort(li,Comparator.reverseOrder());
        System.out.println("Descending order:"+li);
    }
}
