// Variant 8 of the prime solution (renamed identifiers)
public class Solution {
    public static boolean isPrime(int a) {
        if (a < 2) return false;
        for (int offset = 2; offset * offset <= a; offset++) {
            if (a % offset == 0) return false;
        }
        return true;
    }
}
