// Variant 1 of the fibonacci solution (renamed identifiers)
public class Solution {
    public static long fib(int first) {
        long result = 0;
        long second = 1;
        for (int index = 0; index < first; index++) {
            long data = result + second;
            result = second;
            second = data;
        }
        return result;
    }
}
