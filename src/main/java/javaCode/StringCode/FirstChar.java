package main.java.javaCode.StringCode;

public class FirstChar {
    public static void main(String[] args)
    {
        String s="Vijay Pratap Sharma";
        String split[]=s.split(" ");
        int n=split.length;
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<1;j++)
            {
                char ch=split[i].charAt(j);
                System.out.print(ch+".");
            }
        }
        System.out.print(split[n-1]);
    }
}
