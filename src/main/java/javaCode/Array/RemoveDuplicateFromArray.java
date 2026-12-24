package main.java.javaCode.Array;

public class RemoveDuplicateFromArray {
    public static void main(String[] args) {
        int a[]={2,4,6,2,3,4,6};
        removeDuplicate(a);
    }
    public static void removeDuplicate(int a[]){
        int index=0;
        for (int i = 0; i < a.length; i++) {
            boolean isDuplicate=false;
            for (int j = 0; j < index; j++) {
                if(a[i]==a[j]){
                    isDuplicate=true;
                    break;
                }
            }
            if(!isDuplicate){
                a[index++]=a[i];
            }
            else {
                System.out.print(a[i]+" ");
            }
        }
        System.out.println("\nRemoved Duplicate:");
        for (int i=0;i<index;i++){
            System.out.print(a[i]+" ");
        }
    }
}
