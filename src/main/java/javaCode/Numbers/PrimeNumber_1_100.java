package main.java.javaCode.Numbers;

public class PrimeNumber_1_100 {
    public static void main(String[] args) {
        int n = 100;
        for (int i = 1; i < n; i++) {
            int temp = 0;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    temp = temp + 1;
                }
            }
            if (temp == 0) {
                System.out.print(i + ",");
            }
        }
    }
}
