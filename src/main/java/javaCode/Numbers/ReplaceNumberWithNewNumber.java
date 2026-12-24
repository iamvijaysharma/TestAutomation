package main.java.javaCode.Numbers;

public class ReplaceNumberWithNewNumber {
    public static void main(String[] args) {
        int n = 10007;
        int res = 0, place = 1;
        while (n > 0) {
            int digit = n % 10;
            if (digit == 0) {
                digit = 5;
            }
            res = res + digit * place;
            place = place * 10;
            n = n / 10;
        }
        System.out.println(res);
    }
}
