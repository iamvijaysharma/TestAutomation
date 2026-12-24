package main.java.javaCode.StringCode;

public class ChangeFirstCharToUpperCase {
    public static void main(String[] args) {
        String s= "I am an Automation tester";
        String res="";
        String split[]=s.split(" ");
        for(int i=0;i< split.length;i++){
            String word=split[i];
            String nword="";
            for (int j = 0; j < word.length(); j++) {
                char ch=word.charAt(j);
                if(j==0){
                    nword=nword+Character.toUpperCase(ch);
                }else{
                    nword=nword+Character.toLowerCase(ch);
                }
            }
            res=res+nword+" ";
        }
        System.out.println(res);
    }
}
