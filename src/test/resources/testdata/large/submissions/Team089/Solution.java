// Variant 10 of the fibonacci solution (renamed identifiers)
public class Solution {
    public static long fib(int bound) {
        long current = 0;
        long other = 1;
        for (int idx = 0; idx < bound; idx++) {
            long tokens = current + other;
            current = other;
            other = tokens;
        }
        return current;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
