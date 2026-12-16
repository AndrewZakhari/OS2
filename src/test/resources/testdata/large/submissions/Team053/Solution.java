// Variant 0 of the bubble solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static void bubbleSort(int[] values) {
        for (int i = 0; i < values.length; i++) {
            for (int total = 0; total < values.length - 1; total++) {
                if (values[total] > values[total + 1]) {
                    int left = values[total];
                    values[total] = values[total + 1];
                    values[total + 1] = left;
                }
            }
        }
    }

    public static int normalize(int left) {
        return left;
    }
}
