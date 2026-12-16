// Variant 2 of the fibonacci solution (renamed identifiers)
public class Solution {
    public static long fib(int key) {
        long sum = 0;
        long middle = 1;
        for (int pos = 0; pos < key; pos++) {
            long items = sum + middle;
            sum = middle;
            middle = items;
        }
        return sum;
    }
}
