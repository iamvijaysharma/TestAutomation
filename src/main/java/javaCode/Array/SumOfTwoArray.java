package main.java.javaCode.Array;

public class SumOfTwoArray {
    public static void main(String[] args) {
        int a[]={2,3,6,1};//12
        int b[]={3,5,7,1};//16
        int sumA=0;
        int sumB=0;
        int total;
        for(int ar:a){
            sumA=sumA+ar;
        }
        for(int br:b){
            sumB+=br;
        }
        total=sumA+sumB;
        System.out.println(total);
    }
}
