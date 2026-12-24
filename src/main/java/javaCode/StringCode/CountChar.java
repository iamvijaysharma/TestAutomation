package main.java.javaCode.StringCode;

public class CountChar {
    public static void main(String[] args)
    {
        String s="Automation Tester for web";
        s=s.replace(" ","");
        int count=0;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            count++;

        }
        System.out.println("Total char is: "+count);
    }
}
