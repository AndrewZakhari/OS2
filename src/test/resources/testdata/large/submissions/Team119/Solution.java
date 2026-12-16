// Variant 1 of the prime solution (renamed identifiers)
public class Solution {
    public static boolean isPrime(int first) {
        if (first < 2) return false;
        for (int index = 2; index * index <= first; index++) {
            if (first % index == 0) return false;
        }
        return true;
    }
}
