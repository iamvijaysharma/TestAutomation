package main.java.javaCode.useOfStatic;

public class OverLoadStaticMethod {
    public static void main(String[] args) {
        m1();
        m1(10);
        m1(10,20);

    }
    public static void m1(){
        System.out.println("This is m1 without parameter");
    }
    public static void m1(int a){
        System.out.println("This is m1 with single parameter");
    }
    public static void m1(int a,int b){
        System.out.println("This is m1 with two parameter");
    }
}
