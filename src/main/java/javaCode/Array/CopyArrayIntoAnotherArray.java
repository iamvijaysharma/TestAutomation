package main.java.javaCode.Array;

import java.lang.reflect.Array;
import java.util.Arrays;

public class CopyArrayIntoAnotherArray {
    public static void main(String args[]) {
    copyArray();
    }

    public static void copyArray() {
        int oArray[] = {2, 3, 1, 4, 2};
        int copy[] = new int[oArray.length];
        for (int i = 0; i < oArray.length; i++) {
            copy[i] = oArray[i];
        }
        System.out.println("Copied Array:" + Arrays.toString(oArray));
    }
}