package main.java.javaCode.StringCode;

public class SortString {
    public static void main(String[] args) {
            String s1="zebra";
            int[] index = new int[256];
            for(int i=0;i<s1.length();i++){
                char ch = s1.charAt(i);
                index[(int) ch]++;
            }
            String sorted = "";
            for (int i = 0; i < 256; i++) {
                while (index[i] > 0) {
                    sorted += (char) i;
                    index[i]--;
                }
            }
            System.out.println(sorted);
    }
}
