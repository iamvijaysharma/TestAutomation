package main.java.javaCode.Patterns;

public class InvertedRightTriangle {
    public static void main(String[] args) {
        patter1();
    }

    public static void patter1() {
        for (int i = 1; i < 6; i++) {//1
            for (int j = i; j < 6; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {//1
                System.out.print("*");//*
            }
            System.out.println();
        }
    }
}
