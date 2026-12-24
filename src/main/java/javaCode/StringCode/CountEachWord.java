package main.java.javaCode.StringCode;

public class CountEachWord {
    public static void main(String[] args) {
        String s = "Automation Tester For API";
        String split[] = s.split(" ");
        for (int i = 0; i < split.length; i++) {
            String word = split[i];
            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                count++;
            }
            System.out.print(split[i] + "-" + count + ",");
        }
    }
}
