package main.java.javaCode.StringCode;

public class FirstNonRepeatedChar {
    public static void main(String[] args) {
        String s="automation";
        int freq[]=new int[256];
        char ch=0;
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        for (int i = 0; i < s.length(); i++) {
            if(freq[s.charAt(i)]==1){
                ch=s.charAt(i);
                break;
            }
        }
        System.out.println(ch);
    }
}
