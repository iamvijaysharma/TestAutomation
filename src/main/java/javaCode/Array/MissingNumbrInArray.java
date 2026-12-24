package main.java.javaCode.Array;

public class  MissingNumbrInArray {
    public static void main(String[] args) {
        int a[]={1,2,3,5,6,8,9,10,15,13};
        for (int i = 1; i < 16; i++) {
            boolean found=false;
            for (int j = 0; j < a.length; j++) {
                if(i==a[j]){
                    found=true;
                }
            }
            if(!found){
                System.out.println(i);
            }
        }
    }
}
