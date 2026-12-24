package main.java.javaCode.StringCode;

public class MergeLetterByLetterAlternately {
    public static void main(String[] args) {
        String s= "Ram Jam";
        String split[]=s.split(" ");
        String w1=split[0];
        String w2=split[1];
        StringBuilder res=new StringBuilder();
        int len=Math.max(w1.length(),w2.length());
        for (int i = 0; i < len; i++) {
            if(i<w1.length()){
                res.append(w1.charAt(i));
            }
            if (i<w2.length()){
                res.append(w2.charAt(i));
            }
        }
        System.out.println(res);
    }
}
