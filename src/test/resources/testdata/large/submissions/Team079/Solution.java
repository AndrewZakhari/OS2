// Variant 0 of the fibonacci solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long fib(int left) {
        long total = 0;
        long right = 1;
        for (int i = 0; i < left; i++) {
            long values = total + right;
            total = right;
            right = values;
        }
        return total;
    }

    public static int normalize(int left) {
        return left;
    }
}
