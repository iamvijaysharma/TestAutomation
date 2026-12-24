package main.java.javaCode.Array;

public class DuplicateForCharArray {
    public static void main(String[] args) {
        char[] arr = {'2','3','4','5','3','4','2'};

        System.out.println("Duplicate elements:");
        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;

            // Check if this element was already checked
            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate)
                continue;

            // Count how many times it appears
            int count = 0;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > 0) {
                System.out.println(arr[i]);
            }
        }
    }
}
