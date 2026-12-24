package main.java.javaCode.Recuession;

public class Factorial {
    public static void main(String args[]) {
        System.out.println(fact1(5));
        System.out.println(rFact(5));
    }
    public static int fact1(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }
    public static int rFact(int n) {
        if (n == 1) {
            return 1;
        }
        return n * rFact(n - 1);
    }
}
