package main.java.javaCode.Array;

public class CommonValueInTwoArray {
    public static void main(String[] args) {
        int a[]={2,3,6,1};
        int b[]={3,5,7,1};
        for(int ar:a){
            for(int br:b){
                if(ar==br){
                    System.out.println("Common value are:"+ar);
                }
            }
        }
        withForLoop();
    }
    public static void withForLoop(){
        int a[]={2,3,6,1};
        int b[]={3,5,7,1};
        for(int i=0;i<a.length;i++){
            for(int j=0;j<b.length;j++){
                if(a[i]==b[j]){
                    System.out.println("Common value are :"+a[i]);
                }
            }
        }
    }
}
