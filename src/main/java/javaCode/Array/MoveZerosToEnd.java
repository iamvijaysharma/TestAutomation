package main.java.javaCode.Array;

import java.util.Arrays;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        int arr[] = {2, 0, 10, 3, 0, 1, 0, 20};
        int[] res = new int[arr.length];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                res[index++] = arr[i];
            }
        }
        while (index > arr.length) {
            res[index++] = 0;
        }
//        System.out.println(Arrays.toString(res));
        for (int num:res){
            System.out.print(num+" ");
        }
    }
}
