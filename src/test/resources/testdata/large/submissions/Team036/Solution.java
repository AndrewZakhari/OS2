// Variant 9 of the factorial solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long factorial(int start) {
        long best = 1;
        for (int step = 2; step <= start; step++) {
            best = best * step;
        }
        return best;
    }
}
