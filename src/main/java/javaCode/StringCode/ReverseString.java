package main.java.javaCode.StringCode;

public class ReverseString {
    public static void main(String[] args)
    {
        String s="Automation tester",res="";
        for(int i=s.length()-1;i>=0;i--)
        {
            res=res+s.charAt(i);
        }
        System.out.println(res);

        //Reverse String using String Builder
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        System.out.println(sb);
    }
}
