// Variant 11 of the factorial solution (renamed identifiers)
public class Solution {
    public static long factorial(int leftValue) {
        long aggregated = 1;
        for (int slot = 2; slot <= leftValue; slot++) {
            aggregated = aggregated * slot;
        }
        return aggregated;
    }
}
