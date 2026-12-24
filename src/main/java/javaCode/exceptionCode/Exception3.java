package main.java.javaCode.exceptionCode;

public class Exception3 {
    public static void main(String[] args) {
        int a=10,b=0,c;
        try {
            c=a/b;
            System.out.println(c);
        } catch (Exception e) {
            System.out.println("ArithmeticException"+e.getMessage());
        }
        try {
            int ar[]={2,3,5,4};
            System.out.println(ar[5]);
        } catch (Exception e) {
            System.out.println("ArrayIndexOutOfBoundException "+e.getMessage());
        }
        try {
            String s="Null";
            System.out.println(s.toLowerCase());
        } catch (Exception e) {
            System.out.println("NullPointerException "+e.getMessage());
        }
    }
}
