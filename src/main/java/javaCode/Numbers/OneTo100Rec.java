package main.java.javaCode.Numbers;

public class OneTo100Rec {
    public static void main(String args[]){
        num(5,99);
    }
    public static void num(int stNum, int endNum){
        if(stNum<=endNum){
            System.out.println(stNum);
            stNum++;
            num(stNum,endNum);
        }
    }
}
