// Variant 6 of the maxmin solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int max(int[] sequence) {
        int value = sequence[0];
        for (int counter = 1; counter < sequence.length; counter++) {
            if (sequence[counter] > value) {
                value = sequence[counter];
            }
        }
        return value;
    }

    public static int min(int[] sequence) {
        int value = sequence[0];
        for (int counter = 1; counter < sequence.length; counter++) {
            if (sequence[counter] < value) {
                value = sequence[counter];
            }
        }
        return value;
    }
}
