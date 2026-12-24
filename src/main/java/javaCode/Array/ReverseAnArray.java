package main.java.javaCode.Array;

public class ReverseAnArray {
    public static void main(String[] args) {
        int a[]={2,3,4,6};
        int start=0;
        int end=a.length-1;
        while(start<end){
            int temp=a[start];
            a[start]=a[end];
            a[end]=temp;
            start++;
            end--;
        }

        for (int num:a){
            System.out.print(num+" ");
        }
    }
}
