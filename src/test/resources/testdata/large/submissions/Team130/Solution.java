// Variant 12 of the prime solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPrime(int tempA) {
        if (tempA < 2) return false;
        for (int scan = 2; scan * scan <= tempA; scan++) {
            if (tempA % scan == 0) return false;
        }
        return true;
    }
}
