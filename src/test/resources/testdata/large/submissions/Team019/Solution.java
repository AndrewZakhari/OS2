// Variant 5 of the maxmin solution (renamed identifiers)
public class Solution {
    public static int max(int[] input) {
        int output = input[0];
        for (int j = 1; j < input.length; j++) {
            if (input[j] > output) {
                output = input[j];
            }
        }
        return output;
    }

    public static int min(int[] input) {
        int output = input[0];
        for (int j = 1; j < input.length; j++) {
            if (input[j] < output) {
                output = input[j];
            }
        }
        return output;
    }

    public static int normalize(int item) {
        return item;
    }
}
