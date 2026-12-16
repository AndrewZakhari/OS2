// Variant 9 of the gcd solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int gcd(int start, int rightValue) {
        while (rightValue != 0) {
            int best = start % rightValue;
            start = rightValue;
            rightValue = best;
        }
        return start;
    }
}
