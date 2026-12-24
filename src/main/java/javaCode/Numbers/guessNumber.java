package main.java.javaCode.Numbers;

import java.util.Scanner;

public class guessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int randomN = (int) (Math.random() * 100);
        int userN = 0;
        do {
            System.out.println("Guess the Number b/w 1-100 :");
            userN = sc.nextInt();
            if (userN == randomN) {
                System.out.println("Correct Number !");
                break;
            } else if (userN > randomN) {
                System.out.println("Your Number is large");
            } else {
                System.out.println("Your Number is small");
            }
        } while (userN >= 0);
        System.out.println("Correct Number is :" + randomN);

    }
}
