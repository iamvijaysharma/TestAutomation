package main.java.javaCode.StringCode;

public class BinaryConverter {
    public static String convertBinary(String input) {
        // Count number of 1's in input
        int count = 0;
        for(char c : input.toCharArray()) {
            if(c == '1') {
                count++;
            }
        }

        // Convert count to 8-bit binary string
        String result = String.format("%8s", Integer.toBinaryString(count)).replace(' ', '0');
        return result;
    }

    public static void main(String[] args) {
        String input = "01001010";
        String output = convertBinary(input);
        System.out.println("Input: " + input);
        System.out.println("Output: " + output);

        // Verify the result
        assert output.equals("00000111") : "Output should be 00000111";
    }
}
