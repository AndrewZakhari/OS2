// Variant 9 of the fibonacci solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long fib(int start) {
        long best = 0;
        long rightValue = 1;
        for (int step = 0; step < start; step++) {
            long collection = best + rightValue;
            best = rightValue;
            rightValue = collection;
        }
        return best;
    }
}
