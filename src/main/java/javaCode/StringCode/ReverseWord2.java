package main.java.javaCode.StringCode;

public class ReverseWord2 {
    //This function will reverse each word at same position o/p-noitamotuA rteseT rof beW
    public static void main(String[] args) {
        String s = "Automation Tesetr for Web", res = "";
        String split[] = s.split(" ");
        for (int i = 0; i < split.length; i++) {
            String word = split[i];
            String rev = "";
            for (int j = word.length() - 1; j >= 0; j--) {
                rev = rev + word.charAt(j);
            }
            res = res + rev + " ";
        }
        System.out.println(res);
    }
}
