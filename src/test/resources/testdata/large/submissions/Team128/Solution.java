// Variant 10 of the prime solution (renamed identifiers)
public class Solution {
    public static boolean isPrime(int bound) {
        if (bound < 2) return false;
        for (int idx = 2; idx * idx <= bound; idx++) {
            if (bound % idx == 0) return false;
        }
        return true;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
