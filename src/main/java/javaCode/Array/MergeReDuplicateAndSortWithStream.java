package main.java.javaCode.Array;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class MergeReDuplicateAndSortWithStream {
    public static void main(String[] args) {
        int a[]={1,2,5,6};
        int b[]={1,3,4,6};
        int res[]= IntStream.concat(Arrays.stream(a),Arrays.stream(b))//merge
                .distinct()//remove duplicate
                .sorted()//sort
                .toArray();//back to array
        System.out.println(Arrays.toString(res));
        // Reversed order
        Integer res1[]=IntStream.concat(Arrays.stream(a),Arrays.stream(b))//merge
                .boxed()//convert int to Integer
                .distinct()//remove duplicate
                .sorted(Comparator.reverseOrder())//sort in reverse order
                .toArray(Integer[]::new);//back to integer
        System.out.println(Arrays.toString(res1));

    }
}
