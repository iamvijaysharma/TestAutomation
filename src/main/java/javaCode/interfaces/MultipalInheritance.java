package main.java.javaCode.interfaces;

public class MultipalInheritance {
    public static void main(String[] args) {
       Chicken c= new Chicken();
       c.eat();
       c.fly();
    }
}
interface Animal{
    void eat();
}
interface Bird{
    void fly();
}
class Chicken implements Animal, Bird{
    public void eat(){
        System.out.println("Eating");
    }
    public void fly(){
        System.out.println("Flying..");
    }

}
