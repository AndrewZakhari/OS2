// Variant 4 of the gcd solution (renamed identifiers)
public class Solution {
    public static int gcd(int candidate, int bValue) {
        while (bValue != 0) {
            int answer = candidate % bValue;
            candidate = bValue;
            bValue = answer;
        }
        return candidate;
    }
}
