package main.java.javaCode.StringCode;

public class ReverseWord1 {
    //this fuction will reverse the index of each word .o/p-web for Tester Automation
    public static void main(String[] args)
    {
        String s="Automation Tetser for web",res="";
        String split[]= s.split(" ");
        for(int i=split.length-1;i>=0;i--)
        {
            res=res+split[i]+" ";
        }
        System.out.println(res);
    }
}
