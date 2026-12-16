// Variant 8 of the fibonacci solution (renamed identifiers)
public class Solution {
    public static long fib(int a) {
        long count = 0;
        long mid = 1;
        for (int offset = 0; offset < a; offset++) {
            long source = count + mid;
            count = mid;
            mid = source;
        }
        return count;
    }
}
