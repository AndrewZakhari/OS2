// Variant 0 of the sum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int sum(int[] values) {
        int total = 0;
        for (int i = 0; i < values.length; i++) {
            total = total + values[i];
        }
        return total;
    }

    public static int normalize(int left) {
        return left;
    }
}
