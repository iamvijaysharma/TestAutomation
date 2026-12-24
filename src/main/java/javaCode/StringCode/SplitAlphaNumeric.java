package main.java.javaCode.StringCode;

public class SplitAlphaNumeric {
    public static void main(String[] args) {
        String s="ab36cd67jk89";
        String s1="";
        String s2="";
        for (int i = 0; i < s.length(); i++) {
            char ch=s.charAt(i);
            if(ch>='a' | ch>='z'){
                s1+=ch;
            } else if (ch>='0' | ch>='9') {
                s2+=ch;
            }
        }
        System.out.println(s1+" "+s2);
    }
}
