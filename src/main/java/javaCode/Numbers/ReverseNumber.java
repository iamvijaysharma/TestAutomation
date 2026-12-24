package main.java.javaCode.Numbers;

//Check number is two digit then reverse a number
public class ReverseNumber {
    public static void main(String[] args) {
        int n = 12, rem, rev = 0;
        if (n > 10 && n < 99) {
            while (n != 0) {
                rem = n % 10;
                rev = rev * 10 + rem;
                n = n / 10;
            }
            System.out.println(rev);
        } else {
            System.out.println("Number is not two digit");
        }
    }
}
