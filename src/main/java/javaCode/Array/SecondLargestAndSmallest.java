package main.java.javaCode.Array;

public class SecondLargestAndSmallest {
    public static void main(String[] args) {
        int arr[] = {2,3,5,1,7,9,8};
        int max=0,secMax=0;
        int min=1000,secMin=1000;
        for(int i=0;i< arr.length;i++){
            if(arr[i]>max ){
                secMax=max;
                max=arr[i];
            } else if (arr[i]>secMax & arr[i]!=max) {
                secMax=arr[i];
            }
            if(arr[i]<min){
                secMin=min;
                min=arr[i];
            } else if (arr[i]<min & arr[i]!=min) {
                secMin=arr[i];
            }
        }
        System.out.println(secMax);
        System.out.println(secMin);
    }
}
