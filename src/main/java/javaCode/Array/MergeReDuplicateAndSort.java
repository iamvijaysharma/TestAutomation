package main.java.javaCode.Array;

import java.util.*;

public class MergeReDuplicateAndSort {
    public static void main(String[] args) {
        int[] a={2,3,5,6};
        int b[]={2,4,5,9};
        int res[]=new int[a.length+b.length];
        //Merge Array into single array
        for (int i = 0; i < a.length; i++) {
            res[i]=a[i];
        }
        for (int i = 0; i < b.length; i++) {
            res[a.length+i]=b[i];
        }
        System.out.println(Arrays.toString(res));
        //remove duplicate
        Set<Integer> dup=new HashSet<>();
        for (int hs:res){
            dup.add(hs);
        }
        //This will print in sorted order
        System.out.println(dup);
        //Sort into reversed order
        List<Integer> ls=new ArrayList<>(dup);
        Collections.sort(ls,Comparator.reverseOrder());
        System.out.println(ls);

    }
}
