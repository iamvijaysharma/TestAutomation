package main.java.javaCode.Numbers;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EvenOddPrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Starting point:");
        int stPoint = sc.nextInt();
        System.out.println("Enter Ending point:");
        int endPoint = sc.nextInt();
        List<Integer> even = new ArrayList<>();
        List<Integer> odd = new ArrayList<>();
        List<Integer> prime = new ArrayList<>();
        for (int i = stPoint; i <= endPoint; i++) {
            if (i % 2 == 0) {
                even.add(i);
            } else {
                odd.add(i);
            }
            int count = 0;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    count += 1;
                }
            }
            if (count == 0) {
                prime.add(i);
            }
        }
        System.out.println(even);
        System.out.println(odd);
        System.out.println(prime);
    }
}
