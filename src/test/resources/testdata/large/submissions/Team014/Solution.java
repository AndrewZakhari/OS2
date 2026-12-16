// Variant 0 of the maxmin solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int min(int[] values) {
        int total = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] < total) {
                total = values[i];
            }
        }
        return total;
    }

    public static int max(int[] values) {
        int total = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > total) {
                total = values[i];
            }
        }
        return total;
    }

    public static int normalize(int left) {
        return left;
    }
}
