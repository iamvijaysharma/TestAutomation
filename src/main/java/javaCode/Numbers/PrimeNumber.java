package main.java.javaCode.Numbers;

public class PrimeNumber {
    public static void main(String[] args) {
        int n = 6, temp = 0;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                temp = temp + 1;
            }
        }
        if (temp == 0) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not Prime Number");
        }
    }
}
