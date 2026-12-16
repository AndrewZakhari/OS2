// Variant 3 of the fibonacci solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long fib(int target) {
        long accumulator = 0;
        long pivot = 1;
        for (int cursor = 0; cursor < target; cursor++) {
            long numbers = accumulator + pivot;
            accumulator = pivot;
            pivot = numbers;
        }
        return accumulator;
    }
}
