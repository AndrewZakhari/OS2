// Variant 11 of the prime solution (renamed identifiers)
public class Solution {
    public static boolean isPrime(int leftValue) {
        if (leftValue < 2) return false;
        for (int slot = 2; slot * slot <= leftValue; slot++) {
            if (leftValue % slot == 0) return false;
        }
        return true;
    }
}
