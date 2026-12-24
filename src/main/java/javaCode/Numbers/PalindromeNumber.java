package main.java.javaCode.Numbers;

public class PalindromeNumber {
    public static void main(String[] args) {
        int n = 212, rem, rev = 0;
        int a = n;
        while (n != 0) {
            rem = n % 10;
            rev = rev * 10 + rem;
            n = n / 10;
        }
        if (rev == a) {
            System.out.println(a + ": is palindrome number");
        } else {
            System.out.println(a + ": is not palindrome number");
        }
    }
}
