// Variant 0 of the prime solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPrime(int left) {
        if (left < 2) return false;
        for (int i = 2; i * i <= left; i++) {
            if (left % i == 0) return false;
        }
        return true;
    }

    public static int normalize(int left) {
        return left;
    }
}
