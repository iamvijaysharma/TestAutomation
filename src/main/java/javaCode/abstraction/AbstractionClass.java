package main.java.javaCode.abstraction;

public class AbstractionClass {
    public static void main(String[] args) {
        Dog d= new Dog();
        d.eat();
        d.run();
    }
}
abstract class Animal{
    abstract void eat();//Abstract Method
    void run(){
        System.out.println("Concrete Method..");
    }
    Animal(){
        System.out.println("Constructor");
    }
}
class Dog extends Animal{
    void eat(){
        System.out.println("Eating...");
    }
}