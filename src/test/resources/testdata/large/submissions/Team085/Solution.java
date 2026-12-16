// Variant 6 of the fibonacci solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long fib(int aValue) {
        long value = 0;
        long b = 1;
        for (int counter = 0; counter < aValue; counter++) {
            long sequence = value + b;
            value = b;
            b = sequence;
        }
        return value;
    }
}
