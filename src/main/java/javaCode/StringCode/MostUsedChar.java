package main.java.javaCode.StringCode;

public class MostUsedChar {
    public static void main(String[] args) {
        String s= "Automation Tester for Webeee";
        s=s.toLowerCase();
        int freq[] =new int[256];
        for(int i=0;i<s.length();i++){
           char ch = s.charAt(i);
           if(ch!=' '){
               freq[ch]++;
           }
        }
        int max=-1;
        char maxChar=' ';
        for(int i=0;i<s.length();i++){
            char ch =s.charAt(i);
            if(ch!=' '&freq[ch]>max){
                max=freq[ch];
                maxChar=ch;
            }
        }
        System.out.println(maxChar);
    }
}
