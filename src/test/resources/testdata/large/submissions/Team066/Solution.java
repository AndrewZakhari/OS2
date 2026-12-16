// Variant 0 of the binarysearch solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int binarySearch(int[] values, int left) {
        int i = 0;
        int total = values.length - 1;
        while (i <= total) {
            int right = (i + total) / 2;
            if (values[right] == left) return right;
            if (values[right] < left) {
                i = right + 1;
            } else {
                total = right - 1;
            }
        }
        return -1;
    }

    public static int normalize(int left) {
        return left;
    }
}
