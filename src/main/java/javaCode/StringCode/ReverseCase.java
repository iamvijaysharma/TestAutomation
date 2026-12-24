package main.java.javaCode.StringCode;

public class ReverseCase {
    public static void main(String[] args)
    {
        String s="Automation Tester for Web",res="";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isUpperCase(ch))
            {
                res=res+Character.toLowerCase(ch);
            }else
                res=res+Character.toUpperCase(ch);
        }
        System.out.println(res);
    }
}
