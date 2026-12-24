package main.java.javaCode.StringCode;

import java.util.Random;

public class RandomString {
    public static void main(String[] args) {
        System.out.println(randomLengthString(10));
    }
    public static String randomLengthString(int len){
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String randomString = "";
        int length = len;
        Random rand = new Random();
        char[] text = new char[length];
        for (int i = 0; i<length; i++)
        {
            text[i] = characters.charAt(rand.nextInt(characters.length()));
        }
        for (int i = 0; i< text.length; i++)
        {
            randomString += text[i];
        }
        return randomString;
    }
}
