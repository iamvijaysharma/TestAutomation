package main.java.javaCode.Numbers;

public class OddEven {
    public static void main(String[] args) {
        int n=12;
        if(n%2==0){
            System.out.println("Even Number");
        }else {
            System.out.println("Odd Number");
        }
        String res[]={"Even","Odd"};
        System.out.println(res[n%2]);
    }
}
