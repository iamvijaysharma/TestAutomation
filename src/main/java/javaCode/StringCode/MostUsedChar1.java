package main.java.javaCode.StringCode;

public class MostUsedChar1 {
    public static void main(String[] args) {
        String a="automation tetser for web";
        mostUsedCha(a);
    }
    public static void mostUsedCha(String s){
        int freq[]=new int[256];
        char mostfreqCh=s.charAt(0);
        int maxcount=0;
        for(char ch:s.toCharArray()){
            if(ch==' '){
                continue;
            }
            freq[ch]++;
            if(freq[ch]>maxcount){
                maxcount=freq[ch];
                mostfreqCh=ch;
            }
        }
        System.out.println(mostfreqCh);
        System.out.println(maxcount);
    }
}
