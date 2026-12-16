// Variant 5 of the bubble solution (renamed identifiers)
public class Solution {
    public static void bubbleSort(int[] input) {
        for (int j = 0; j < input.length; j++) {
            for (int output = 0; output < input.length - 1; output++) {
                if (input[output] > input[output + 1]) {
                    int item = input[output];
                    input[output] = input[output + 1];
                    input[output + 1] = item;
                }
            }
        }
    }

    public static int normalize(int item) {
        return item;
    }
}
