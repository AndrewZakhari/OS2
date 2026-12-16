// Variant 10 of the factorial solution (renamed identifiers)
public class Solution {
    public static long factorial(int bound) {
        long current = 1;
        for (int idx = 2; idx <= bound; idx++) {
            current = current * idx;
        }
        return current;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
