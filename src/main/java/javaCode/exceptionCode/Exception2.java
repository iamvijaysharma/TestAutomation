package main.java.javaCode.exceptionCode;

public class Exception2 {
    public static void main(String []args){
        int[] num1 = {100,20,40};
        int num2[] = {5,0,4};
        for(int i=0;i< num1.length;i++){
            System.out.println(divide(num1[i],num2[i] ));
        }
        System.out.println("Exception Handles");
    }
    public static int divide(int a, int b){
        try {
           String str=null;
           str.toLowerCase();
            return a/b;
        }catch (ArithmeticException e){
            System.out.println("Arithmetic Exception");
            return -1;
        }catch (NullPointerException e){
            System.out.println("Null Pointer exception");
            return -1;
        }catch (Exception e){
            System.out.println(e);
            return -1;
        }

    }
}
