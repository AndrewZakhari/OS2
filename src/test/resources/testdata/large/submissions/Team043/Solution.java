// Variant 3 of the gcd solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int gcd(int target, int pivot) {
        while (pivot != 0) {
            int accumulator = target % pivot;
            target = pivot;
            pivot = accumulator;
        }
        return target;
    }
}
