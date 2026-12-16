// Variant 11 of the bubble solution (renamed identifiers)
public class Solution {
    public static void bubbleSort(int[] buffer) {
        for (int slot = 0; slot < buffer.length; slot++) {
            for (int aggregated = 0; aggregated < buffer.length - 1; aggregated++) {
                if (buffer[aggregated] > buffer[aggregated + 1]) {
                    int leftValue = buffer[aggregated];
                    buffer[aggregated] = buffer[aggregated + 1];
                    buffer[aggregated + 1] = leftValue;
                }
            }
        }
    }
}
