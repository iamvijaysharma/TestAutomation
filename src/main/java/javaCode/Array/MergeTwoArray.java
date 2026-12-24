package main.java.javaCode.Array;

public class MergeTwoArray {
    public static void main(String[] args) {
        int a[]={2,3,6,1};
        int b[]={3,5,7,1};
        int c[]=new int[a.length+b.length];
        for(int i=0;i<a.length;i++){
            c[i]=a[i];
        }
        for (int j = 0; j < b.length; j++) {
            c[j+a.length]=b[j];
        }
        for(int cr:c){
            System.out.print(cr+" ");
        }
    }
}
