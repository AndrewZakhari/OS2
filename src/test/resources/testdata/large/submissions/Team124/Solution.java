// Variant 6 of the prime solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPrime(int aValue) {
        if (aValue < 2) return false;
        for (int counter = 2; counter * counter <= aValue; counter++) {
            if (aValue % counter == 0) return false;
        }
        return true;
    }
}
