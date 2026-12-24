package main.java.javaCode.constructor;

public class OverloadConstructor {
    public static void main(String[] args) {
        OverloadConstructor ov = new OverloadConstructor();
        OverloadConstructor ov1 = new OverloadConstructor(10);
        OverloadConstructor ov2= new OverloadConstructor(10,20);


    }
    OverloadConstructor(){
        System.out.println("OverLoadConstructor without parameter");
    }
    OverloadConstructor(int a){
        System.out.println("OverLoadConstructor with single parameter");
    }
    OverloadConstructor(int a, int b){
        System.out.println("OverLoadConstructor with two parameter");
    }
}
