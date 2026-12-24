package main.java.javaCode.StringCode;

public class RemoveBrackets {

    public static int removeBrackets(String str) {
        int open = 0;
        int removals = 0;

        for (char ch : str.toCharArray()) {
            if (ch == '(') {
                open++;
            } else if (ch == ')') {
                if (open > 0) {
                    open--;  // Found a match
                } else {
                    removals++;  // Unmatched closing bracket
                }
            }
        }

        // Unmatched opening brackets are also to be removed
        return removals + open;
    }

    public static void main(String[] args) {
        String input = "(()))()(((";
        int result = removeBrackets(input);
        System.out.println("Minimum brackets to remove: " + result);
    }
}
