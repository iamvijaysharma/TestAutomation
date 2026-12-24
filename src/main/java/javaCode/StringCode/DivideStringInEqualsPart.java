package main.java.javaCode.StringCode;
//Divide The String into 3 equals parts
public class DivideStringInEqualsPart {
    public static void main(String[] args) {
        String s= "Automation Tester For Web";
        s=s.replaceAll(" ","");
        int len=s.length();
        int parts=len/3;
        String w1=s.substring(0,parts);
        String w2=s.substring(parts,parts*2);
        String w3=s.substring(parts*2);
        System.out.println(w1);
        System.out.println(w2);
        System.out.println(w3);

    }
}
