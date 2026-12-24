package main.java.javaCode.useOfStatic;

public class Utilities {
    public final static String name;
    public static int max(int a, int b){
        if(a>b){
            return a;
        }else {
            return b;
        }
    }
    static {
        name ="Vijay";
    }
}
