package main.java.javaCode.StringCode;

public class ConsecutiveCharacterCount {
    public static void main(String[] args) {
        String s="automationttt";
        char ch[]=s.toCharArray();
        int count=1;
        String res="";
        for (int i = 1; i < ch.length; i++) {
            if(ch[i]==ch[i-1]){
                count++;
            }else {
                res=res+ch[i-1]+count;
                count=1;
            }
        }
        res=res+ch[ch.length-1]+count;
        System.out.println(res);
    }
}
