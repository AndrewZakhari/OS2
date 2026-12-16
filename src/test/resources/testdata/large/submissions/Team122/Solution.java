// Variant 4 of the prime solution (renamed identifiers)
public class Solution {
    public static boolean isPrime(int candidate) {
        if (candidate < 2) return false;
        for (int k = 2; k * k <= candidate; k++) {
            if (candidate % k == 0) return false;
        }
        return true;
    }
}
