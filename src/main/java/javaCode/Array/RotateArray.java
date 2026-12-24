package main.java.javaCode.Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RotateArray {
    public static void main(String[] args) {
        List<Integer> ls=new ArrayList<>(Arrays.asList(1,2,3,4,5));
        int k=2;
        Collections.rotate(ls,k);
        System.out.println(ls);
    }
}
