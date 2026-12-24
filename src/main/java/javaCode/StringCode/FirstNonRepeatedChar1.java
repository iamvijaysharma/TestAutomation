package main.java.javaCode.StringCode;

public class FirstNonRepeatedChar1 {
    public static void main(String[] args) {
        String s="automation";
        char ch[]=s.toCharArray();
        int count=0;
        int nonRepcount=0;
        for (int i = 0; i < s.length(); i++) {
            count=0;
            for (int j = 0; j < s.length(); j++) {
                if(ch[i]==ch[j]){
                    count++;
                }
            }if(count==1){
                //2nd non repeated character in string
                nonRepcount++;
                if(nonRepcount==2){
                    System.out.println(ch[i]);
                    break;
                }
//                System.out.println(ch[i]);
//                break;
            }
        }
        if(nonRepcount<2){
            System.out.println("no 2nd non-repeated character");
        }
    }
}
