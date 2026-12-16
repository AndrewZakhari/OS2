// Variant 11 of the fibonacci solution (renamed identifiers)
public class Solution {
    public static long fib(int leftValue) {
        long aggregated = 0;
        long tempB = 1;
        for (int slot = 0; slot < leftValue; slot++) {
            long buffer = aggregated + tempB;
            aggregated = tempB;
            tempB = buffer;
        }
        return aggregated;
    }
}
