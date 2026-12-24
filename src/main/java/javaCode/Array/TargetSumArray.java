package main.java.javaCode.Array;

public class TargetSumArray {
    public static void main(String[] args) {
        int target=10;
        int []a={2,4,1,8,6,9};
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if(a[i]+a[j]==target){
                    System.out.println(a[i]+","+a[j]);
                    break;
                }
            }
        }
    }
}
