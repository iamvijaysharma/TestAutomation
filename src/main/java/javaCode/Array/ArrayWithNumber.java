package main.java.javaCode.Array;

import java.util.Arrays;

public class ArrayWithNumber {
    public static void main(String[] args) {
        int res[]=createArray(8,3);
        /*for(int value:res){
            System.out.println(value);
        }*/
        System.out.println(Arrays.toString(res));
    }
    public static int[] createArray(int a, int b){
        int arr[]=new int[2];
        arr[0]=a;
        arr[1]=b;
        return arr;
    }
}
