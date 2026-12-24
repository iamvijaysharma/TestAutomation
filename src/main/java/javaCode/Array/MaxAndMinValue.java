package main.java.javaCode.Array;

public class MaxAndMinValue {
    public static void main(String[] args) {
        int a[]={3,2,5,6,1};
        int max=0;//Take some minimum value or Integer.MIN_Value
        int min=999;//Take max value or can take Integer.MAX_Value
        for(int arr:a){
            if(arr>max){
                max=arr;
            }
            if(arr<min){
                min=arr;
            }
        }
        System.out.println(max);
        System.out.println(min);
    }
}
