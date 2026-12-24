package main.java.javaCode.StringCode;

public class PalindromeString {
    public static void main(String[] args)
    {
        String s = "MOM",res="";
        for(int i=s.length()-1;i>=0;i--)
        {
            res=res+s.charAt(i);
        }
        System.out.println(res);
        if(res.contains(s))
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not a Palindrome");
        }
    }
}
