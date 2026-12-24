package main.java.javaCode.Array;

public class SwapPairs {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6,7,8,9};
        for (int i = 0; i < a.length-1; i+=2) {
            int temp=a[i];
            a[i]=a[i+1];
            a[i+1]=temp;
        }
        for(int n:a){
            System.out.print(n+" ");
        }
    }
}
