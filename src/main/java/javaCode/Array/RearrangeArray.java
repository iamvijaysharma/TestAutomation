package main.java.javaCode.Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RearrangeArray {
    //if number is less than num then aad into left side and if number is greater than add into right side along with number
    public static void main(String[] args) {
        List<Integer> input=new ArrayList<>(Arrays.asList(2,5,3,11,52,6,75));
        Collections.sort(input);
        int num=10;
        int index=0;
        while(index<input.size() && input.get(index)<num){
            index++;
        }
        input.add(index,num);
        System.out.println(input);
    }
}
