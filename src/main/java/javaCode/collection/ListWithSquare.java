package main.java.javaCode.collection;

import java.util.Arrays;
import java.util.List;

public class ListWithSquare {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,3,6,4,8);
        for(int li:list){
            if(li%2==0){
                li*=li;
            }
            System.out.print(li+" ");
        }
    }
}
