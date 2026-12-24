package main.java.javaCode.Array;

import java.util.HashSet;

public class DuplicateValueInArray {
    public static void main(String[] args) {
        int num[] = {2, 3, 4, 2, 3, 4};
//        duplicate(num);
        findDuplicate(num);
    }

    //Find the duplicate in Array
    public static void duplicate(int a[]) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();
        for (int ar : a) {
            if (!seen.add(ar)) {
                duplicate.add(ar);
            }
        }
        System.out.println(duplicate);
    }

    //Find duplicate using nested Loop
    public static void findDuplicate(int a[]) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    System.out.print(a[j] + " ");
                    break;
                }
            }
        }
    }
}
