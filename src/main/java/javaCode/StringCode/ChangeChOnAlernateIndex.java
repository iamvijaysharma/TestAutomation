package main.java.javaCode.StringCode;

public class ChangeChOnAlernateIndex {
    public static void main(String[] args) {
        String s = "vijay";
        String res="";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(i%2==0){
                res=res+Character.toUpperCase(ch);
            }else {
                res = res+Character.toLowerCase(ch);
            }
        }
        System.out.println(res);
    }
}
