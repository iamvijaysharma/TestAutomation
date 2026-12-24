package main.java.javaCode.StringCode;

public class ChangingSequence {

    public static int findChangingIndex(int[] arr) {
        if (arr.length < 3) return -1;

        boolean increasing = arr[1] > arr[0];
        boolean hasChanged = false;

        for (int i = 1; i < arr.length - 1; i++) {
            if (increasing && arr[i + 1] < arr[i]) {
                return i;
            } else if (!increasing && arr[i + 1] > arr[i]) {
                return i;
            }
        }

        // If no change found
        return -1;
    }

    public static void main(String[] args) {
        int[] input1 = {-4, -2, 9, 10};       // Output: -1
        int[] input2 = {5, 4, 3, 2, 10, 11};  // Output: 3

        System.out.println("Result 1: " + findChangingIndex(input1));
        System.out.println("Result 2: " + findChangingIndex(input2));
    }
}
