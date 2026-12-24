package main.java.javaCode.Patterns;

/*
 *
 **
 ***
 ****
 *****
 */
public class RightTriangle {
    public static void main(String[] args) {
//        patter1();
        patter2();
    }

    public static void patter1() {
        for (int i = 1; i < 6; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*Flipped Triangle Pattern
        use (char)(j+96)-a,b,c and (char)(j+96)-A,B,C
    */
    public static void patter2() {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print((char)(j+64));
            }
            System.out.println();
        }
    }
}
