package main.java.javaCode.Array;

import java.util.*;

public class SortString {
    static List<String> name = Arrays.asList("Vijay", "Seema", "Shaivanshi", "Kuku", "Duggu");

    public static void main(String args[]) {
        sort1();
        sort2();
    }

    public static void sort1() {
        name.sort(String::compareTo);
        System.out.println("This Is Sort1: " + name);
    }

    public static void sort2() {
        Collections.sort(name, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.compareTo(s2);
            }
        });
        System.out.println("This is sort2: " + name);
    }
}
