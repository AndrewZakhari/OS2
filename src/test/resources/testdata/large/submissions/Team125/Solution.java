// Variant 7 of the prime solution (renamed identifiers)
public class Solution {
    public static boolean isPrime(int leftSide) {
        if (leftSide < 2) return false;
        for (int ptr = 2; ptr * ptr <= leftSide; ptr++) {
            if (leftSide % ptr == 0) return false;
        }
        return true;
    }
}
