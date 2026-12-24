package main.java.javaCode.StringCode;

public class UniqueVowels {
    public static void main(String[] args) {
        String s = "Automation Tester for web";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int count = 0;
            if (ch == 'a' | ch == 'e' | ch == 'i' | ch == 'o' | ch == 'u') {
                count++;
            }
            if (count != 1) {
                System.out.print(ch);
            }
        }
    }
}
