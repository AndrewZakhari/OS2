// Variant 11 of the sum solution (renamed identifiers)
public class Solution {
    public static int sum(int[] buffer) {
        int aggregated = 0;
        for (int slot = 0; slot < buffer.length; slot++) {
            aggregated = aggregated + buffer[slot];
        }
        return aggregated;
    }
}
