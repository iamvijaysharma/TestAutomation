package main.java.javaCode.Patterns;

public class DiagonalPattern {
    public static void main(String[] args) {
        DiagonalPattern dp = new DiagonalPattern();
        dp.leftDiagonal();
        dp.rightDiagonal();
        dp.xDiagonal();

    }

    int n = 5;

    public void leftDiagonal() {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public void rightDiagonal() {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i + j == n + 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public void xDiagonal() {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == j | i + j == n + 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
