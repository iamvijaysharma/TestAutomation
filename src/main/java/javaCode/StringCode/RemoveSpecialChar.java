package main.java.javaCode.StringCode;

public class RemoveSpecialChar {
    public static void main(String[] args) {
        RemoveSpecialChar rm = new RemoveSpecialChar();
//        rm.withPredefine();
        rm.withoutPredefine();
    }

    String s = "Hello@ this$ is java#";
    String res = "";

    public void withPredefine() {
        res = s.replaceAll("[^a-zA-Z0-9 ]", "");
        System.out.println(res);
    }

    public void withoutPredefine() {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch==' '){
                continue;
            }else if ((ch >= 'a' & ch <= 'z') | (ch >= 'A' & ch <= 'Z')) {
                res = res + ch;
            }
        }
        System.out.println(res);
    }
}
