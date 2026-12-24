package main.java.javaCode.StringCode;

import java.util.Stack;

public class ParenthesisMatcher {
    public static void main(String[] args) {
        System.out.println(isParenthesisMatched("()()("));
        System.out.println(isParenthesisMatched("((()))"));

    }
    public static boolean isParenthesisMatched(String str){
        Stack<Character>stack=new Stack<>();
        for (char ch:str.toCharArray()){
            if(ch=='('){
                stack.push(ch);
            } else if (ch==')') {
                if (stack.isEmpty()){
                    return false;
                }
                stack.pop();
            }
        }
        return stack.isEmpty();
        }
    }

