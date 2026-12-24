package main.java.javaCode.StringCode;

public class CommonInCharAndCount {
    public static void main(String[] args) {
        commonCharStringAndCount("seleniumt tester");
    }
    public static void commonCharStringAndCount(String s){
        String sp[]=s.split(" ");
        String w1=sp[0];
        String w2=sp[1];
        int freq1[]=new int[256];
        int freq2[]=new int[256];
        //count frequency for first string
        for (int i = 0; i < w1.length(); i++) {
            freq1[w1.charAt(i)]++;
        }
        //count frequency for second string
        for (int i = 0; i < w2.length(); i++) {
            freq2[w2.charAt(i)]++;
        }
        //find common characters and print total
        for (int i = 0; i < 256; i++) {
            if(freq1[i]>0 && freq2[i]>0){
                int total=freq2[i]+freq1[i];
                System.out.println((char)i+"="+total);
            }
        }
    }
}
