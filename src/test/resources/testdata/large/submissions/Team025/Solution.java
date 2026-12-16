// Variant 11 of the maxmin solution (renamed identifiers)
public class Solution {
    public static int max(int[] buffer) {
        int aggregated = buffer[0];
        for (int slot = 1; slot < buffer.length; slot++) {
            if (buffer[slot] > aggregated) {
                aggregated = buffer[slot];
            }
        }
        return aggregated;
    }

    public static int min(int[] buffer) {
        int aggregated = buffer[0];
        for (int slot = 1; slot < buffer.length; slot++) {
            if (buffer[slot] < aggregated) {
                aggregated = buffer[slot];
            }
        }
        return aggregated;
    }
}
