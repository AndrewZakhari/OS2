// Variant 2 of the prime solution (renamed identifiers)
public class Solution {
    public static boolean isPrime(int key) {
        if (key < 2) return false;
        for (int pos = 2; pos * pos <= key; pos++) {
            if (key % pos == 0) return false;
        }
        return true;
    }
}
