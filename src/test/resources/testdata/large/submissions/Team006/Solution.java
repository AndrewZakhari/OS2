// Variant 5 of the sum solution (renamed identifiers)
public class Solution {
    public static int sum(int[] input) {
        int output = 0;
        for (int j = 0; j < input.length; j++) {
            output = output + input[j];
        }
        return output;
    }

    public static int normalize(int item) {
        return item;
    }
}
