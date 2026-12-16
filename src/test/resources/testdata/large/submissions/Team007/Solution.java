// Variant 6 of the sum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int sum(int[] sequence) {
        int value = 0;
        for (int counter = 0; counter < sequence.length; counter++) {
            value = value + sequence[counter];
        }
        return value;
    }
}
