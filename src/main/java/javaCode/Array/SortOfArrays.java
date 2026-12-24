package main.java.javaCode.Array;

public class SortOfArrays {
    public static void main(String[] args) {
        int a[]={2,4,1,6,2};
        int temp;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]>a[j]){
                    temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
            System.out.print(a[i]+" ");
        }
        System.out.println();
        //print 2nd index value
        System.out.println(a[1]);
    }
}
