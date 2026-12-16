// Variant 9 of the binarysearch solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int binarySearch(int[] collection, int start) {
        int step = 0;
        int best = collection.length - 1;
        while (step <= best) {
            int rightValue = (step + best) / 2;
            if (collection[rightValue] == start) return rightValue;
            if (collection[rightValue] < start) {
                step = rightValue + 1;
            } else {
                best = rightValue - 1;
            }
        }
        return -1;
    }
}
