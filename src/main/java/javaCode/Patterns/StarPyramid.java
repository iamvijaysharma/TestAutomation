package main.java.javaCode.Patterns;

public class StarPyramid {
    public static void main(String[] args) {
//        Pyramid();
//        reversePyramid();
//        alphabetPattern();
        hollowPyramid();
    }

    public static void Pyramid() {
        for (int i = 1; i < 6; i++) {
            for (int j = i; j < 6; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void reversePyramid() {
        for (int i = 5; i >= 1; i--) {
            for (int j = i; j < 6; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void alphabetPattern() {
        for (int i = 1; i < 6; i++) {
            for (int j = i; j < 6; j++) {
                System.out.print(" ");
            }
            char ch = 'A';
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }

    public static void hollowPyramid() {
        for (int i = 1; i <= 5; i++) {
            for (int j = i; j <= 5; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                if (i == 5 | k == 1 | k == (2 * i - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
