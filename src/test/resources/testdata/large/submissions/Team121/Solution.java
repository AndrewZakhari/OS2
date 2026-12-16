// Variant 3 of the prime solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPrime(int target) {
        if (target < 2) return false;
        for (int cursor = 2; cursor * cursor <= target; cursor++) {
            if (target % cursor == 0) return false;
        }
        return true;
    }
}
