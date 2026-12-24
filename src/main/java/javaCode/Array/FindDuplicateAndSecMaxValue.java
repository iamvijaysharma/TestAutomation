package main.java.javaCode.Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

public class FindDuplicateAndSecMaxValue {
    public static void main(String[] args) {
    duplicateAndSecmaxValue();
    }
    public static void duplicateAndSecmaxValue(){
        Integer a[]={3,6,9,2,4,6,8,3,9};
        List<Integer>ls=new ArrayList<>(Arrays.asList(a));
        TreeSet<Integer>seen=new TreeSet<>();
        TreeSet<Integer>dup=new TreeSet<>();
        for (int num:ls){
            if(!seen.add(num)){
                dup.add(num);
            }
        }
        System.out.println(dup);
        int max=dup.last();
        int secmax=dup.lower(max);
        System.out.println(secmax);
    }
}
