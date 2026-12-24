package main.java.javaCode.useOfStatic;

public class OverRide {
    public static void main(String[] args) {
        OverRide ov= new Child();
        Child ch= new Child();
        ov.m1();
        ch.m1();

    }
   public static void m1(){
       System.out.println("This is Parent Class");
   }

}
class Child extends OverRide{
    public static void m1(){
        System.out.println("This is child");
    }
}
