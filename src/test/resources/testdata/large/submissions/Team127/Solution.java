// Variant 9 of the prime solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPrime(int start) {
        if (start < 2) return false;
        for (int step = 2; step * step <= start; step++) {
            if (start % step == 0) return false;
        }
        return true;
    }
}
