package main.java.javaCode.StringCode;

public class RemoveVowels {
    //This will remove the vowels and count of them and then will reverse
    public static void main(String[] args)
    {
        String s="Automation Tester for web",res="";
        int count=0;
        s=s.toLowerCase();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

            if(ch=='a'|ch=='e'|ch=='i'|ch=='o'|ch=='u')
            {
               count++;
            }else
            {
                res=res+ch;
            }
        }
        System.out.println(res);
        System.out.println("total vowels is :"+count);
        String rev="";
        for(int i=res.length()-1;i>=0;i--)
        {
            rev=rev+res.charAt(i);
        }
        System.out.println(rev);
    }
}
