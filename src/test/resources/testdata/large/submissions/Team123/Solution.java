// Variant 5 of the prime solution (renamed identifiers)
public class Solution {
    public static boolean isPrime(int item) {
        if (item < 2) return false;
        for (int j = 2; j * j <= item; j++) {
            if (item % j == 0) return false;
        }
        return true;
    }

    public static int normalize(int item) {
        return item;
    }
}
