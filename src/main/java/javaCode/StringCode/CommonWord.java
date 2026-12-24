package main.java.javaCode.StringCode;

public class CommonWord {
    public static void main(String[] args) {
        String s1 = "Welcome to java", s2 = "You are Welcome";
        String split1[] = s1.split(" ");
        String split2[] = s2.split(" ");
        for (int i = 0; i < split1.length; i++) {
            for (int j = 0; j < split2.length; j++) {
                if (split1[i].contains(split2[j])) {
                    System.out.println("Common word are:" + split2[j]);
                }
            }
        }
    }
}
