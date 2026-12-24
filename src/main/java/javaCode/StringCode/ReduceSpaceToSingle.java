package main.java.javaCode.StringCode;

public class ReduceSpaceToSingle {
    public static void main(String[] args) {
        String s = "  Automation   tester  for Web ";
        String res = s.replaceAll("\\s+", " ");
        //this will remove leading and trailing space
        String res1 = s.replaceAll("\\s+", " ").trim();
        System.out.println(res);
        System.out.println(res1);

    }
}
