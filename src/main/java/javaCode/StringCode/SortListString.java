package main.java.javaCode.StringCode;

import java.util.Arrays;
import java.util.List;

public class SortListString {
    public static void main(String[] args) {
            List<String> name = Arrays.asList("Vijay", "Seema", "Shivanshi", "Kuku", "Duggu");
            name.sort(String::compareTo);
            System.out.println(name);
    }
}
