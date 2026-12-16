// Variant 3 of the factorial solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long factorial(int target) {
        long accumulator = 1;
        for (int cursor = 2; cursor <= target; cursor++) {
            accumulator = accumulator * cursor;
        }
        return accumulator;
    }
}
