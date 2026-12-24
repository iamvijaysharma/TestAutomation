package main.java.javaCode.StringCode;

//Split String into three equals parts
public class SplitStringInEquals {
    public static void main(String[] args) {
        SplitStringInEquals sp = new SplitStringInEquals();
        sp.subString();
//        sp.charAT();
    }

    String s = "Automation Tester For We";
    int len = s.length() / 3;

    //Using sub String
    public void subString() {
        System.out.println(s.substring(0, len));
        System.out.println(s.substring(len, 2 * len));
        System.out.println(s.substring(2 * len));
    }

    public void charAT() {
        if (s.length() % 3 != 0) {
            System.out.println("Can not be Split in equal");
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            System.out.print(s.charAt(i));
            if ((i + 1) % len == 0) {
                System.out.println();
            }
        }
    }
}
