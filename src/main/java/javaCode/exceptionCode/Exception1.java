package main.java.javaCode.exceptionCode;

public class Exception1 {
    public static void main(String args[]){
        int[] numerators ={10, 200, 30, 40};
        int[] denominators = {1,2, 0,3};
        for(int i=0;i< numerators.length;i++){
            System.out.println(divide(numerators[i], denominators[i] ));
        }
        System.out.println("Exception Handles");
    }
    public static int divide(int a, int b){
        try {
            return a/b;
        } catch (Exception e) {
            System.out.println("Cannot divide by zero!");
            return 0; // Return 0 or any other default value
        }
    }
}
